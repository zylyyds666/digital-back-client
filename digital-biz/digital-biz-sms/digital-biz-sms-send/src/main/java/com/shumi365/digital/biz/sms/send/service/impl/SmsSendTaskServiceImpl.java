package com.shumi365.digital.biz.sms.send.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.send.domain.dto.SmsSendTaskAddDTO;
import com.shumi365.digital.biz.sms.send.domain.dto.SmsTestSendDTO;
import com.shumi365.digital.biz.sms.send.domain.enums.SmsSendTypeEnum;
import com.shumi365.digital.biz.sms.send.domain.enums.SmsTaskStatusEnum;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTask;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTaskItem;
import com.shumi365.digital.biz.sms.send.domain.query.SmsSendTaskPageQuery;
import com.shumi365.digital.biz.sms.send.domain.vo.SmsSendTaskVO;
import com.shumi365.digital.biz.sms.send.mapper.SmsSendTaskMapper;
import com.shumi365.digital.biz.sms.send.service.ISmsScheduleService;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskItemService;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.json.JSONUtil;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class SmsSendTaskServiceImpl extends BaseServiceImpl<SmsSendTaskMapper, SmsSendTask>
        implements ISmsSendTaskService {

    @Resource
    private ISmsSendTaskItemService taskItemService;

    @Lazy
    @Resource
    private ISmsScheduleService scheduleService;

    @Override
    public PageVo<SmsSendTask> listByPage(SmsSendTaskPageQuery pageQuery) {
        Page<SmsSendTask> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        // 填充枚举名称
        for (SmsSendTask task : page.getRecords()) {
            if (StrUtil.isNotBlank(task.getSendType())) {
                task.setSendTypeName(SmsSendTypeEnum.getDescByCode(task.getSendType()));
            }
            if (StrUtil.isNotBlank(task.getTaskStatus())) {
                task.setTaskStatusName(SmsTaskStatusEnum.getDescByCode(task.getTaskStatus()));
            }
        }
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsSendTaskVO detail(Long id) {
        SmsSendTask task = getById(id);
        if (null == task) {
            throw new MyException("任务不存在");
        }
        SmsSendTaskVO vo = BeanUtil.toBean(task, SmsSendTaskVO.class);

        // 计算进度
        if (ObjUtil.isNotNull(task.getTotalCount()) && task.getTotalCount() > 0) {
            int totalSuccess = ObjUtil.isNull(task.getSuccessCount()) ? 0 : task.getSuccessCount();
            int percent = (totalSuccess * 100) / task.getTotalCount();
            vo.setProgress(percent + "%");
        }

        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(SmsSendTaskAddDTO addDTO, Long getCustomerId) {
        // 1. 构建任务主表
        SmsSendTask task = BeanUtil.toBean(addDTO, SmsSendTask.class);
        task.setCustomerId(getCustomerId);
        task.setBatchNo(IdUtil.fastSimpleUUID());
        task.setTaskStatus("PENDING");
        task.setTotalCount(0);
        task.setSuccessCount(0);
        task.setFailCount(0);

        if (StrUtil.isBlank(task.getScheduleType())) {
            task.setScheduleType("IMMEDIATE");
        }
        resolveScheduleInfo(task, addDTO);

        // 2. 解析接收号码，构建明细列表
        List<SmsSendTaskItem> items = buildItemsFromAddDTO(task, addDTO);
        if (CollUtil.isEmpty(items)) {
            throw new MyException("没有有效的接收号码");
        }
        task.setTotalCount(items.size());

        // 3. 保存任务和明细
        // 立即发送的任务直接设为SENDING，避免save后再次update
        if ("IMMEDIATE".equals(task.getScheduleType())) {
            task.setTaskStatus("SENDING");
        } else {
            task.setExecutedTimes(0);
        }
        save(task);
        for (SmsSendTaskItem item : items) {
            item.setTaskId(task.getId());
        }
        taskItemService.batchSave(items);

        // 4. 定时发送 → 创建Quartz Job（IMMEDIATE后续接入异步发送）
        if (!"IMMEDIATE".equals(task.getScheduleType())) {
            scheduleService.createScheduleJob(
                    task.getId(),
                    task.getScheduleType(),
                    task.getScheduledAt(),
                    task.getCronExpression(),
                    task.getTotalTimes()
            );
        }
        // TODO: 后续接入异步发送逻辑

        return task.getId();
    }

    /**
     * 根据scheduleType和scheduledAt推导cronExpression并设置到task上
     * <p>
     * 对应截图UI逻辑:
     * - 仅一次(ONCE) → String转Date，用于单次定时触发
     * - 每天该时段(CRON) → 提取时分秒生成cron表达式，scheduledAt置null
     */
    private void resolveScheduleInfo(SmsSendTask task, SmsSendTaskAddDTO addDTO) {
        String scheduleType = task.getScheduleType();
        String timeStr = addDTO.getScheduledAt();
        if (StrUtil.isBlank(timeStr)) {
            return; // 未选时间不处理
        }
        switch (scheduleType) {
            case "ONCE":
                // 完整日期+时间 → 转Date存入scheduledAt
                try {
                    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    task.setScheduledAt(sdf.parse(timeStr));
                } catch (Exception e) {
                    throw new MyException("单次定时时格式错误, 期望: yyyy-MM-dd HH:mm:ss");
                }
                break;

            case "CRON":
                // 仅时分秒 → 提取生成cron
                try {
                    String[] parts = timeStr.split(":");
                    int second = Integer.parseInt(parts[2].trim());
                    int minute = Integer.parseInt(parts[1].trim());
                    int hour = Integer.parseInt(parts[0].trim());
                    task.setCronExpression(String.format("%d %d %d * * ?", second, minute, hour));
                } catch (Exception e) {
                    throw new MyException("执行时间格式错误, 期望: HH:mm:ss");
                }
                task.setScheduledAt(null); // CRON模式不需要完整日期
                break;

            default:
                // IMMEDIATE 不需要处理
                break;
        }
    }

    /**
     * 根据AddDTO解析接收号码来源，构建Item列表
     */
    private List<SmsSendTaskItem> buildItemsFromAddDTO(SmsSendTask task, SmsSendTaskAddDTO addDTO) {
        List<SmsSendTaskItem> items = CollUtil.newArrayList();

        String receiveType = addDTO.getSendType();

        switch (receiveType) {
            case "NORMAL":
                // 普通短信(前端已转为手机号列表)
                if (CollUtil.isNotEmpty(addDTO.getMobileList())) {
                    for (String mobile : addDTO.getMobileList()) {
                        if (StrUtil.isNotBlank(mobile)) {
                            items.add(createItem(mobile.trim(), null));
                        }
                    }
                }
                break;

            case "VARIABLE":
                // 变量短信
                if (CollUtil.isNotEmpty(addDTO.getVariableDataList())) {
                    for (Map<String, String> varMap : addDTO.getVariableDataList()) {
                        String mobile = varMap.get("mobile");
                        if (StrUtil.isBlank(mobile)) {
                            continue;
                        }
                        String varContent = "";
                        varMap.remove("mobile");
                        if (!varMap.isEmpty()) {
                            varContent = cn.hutool.json.JSONUtil.toJsonStr(varMap);
                        }
                        items.add(createItem(mobile.trim(), varContent));
                    }
                }
                break;

            default:
                throw new MyException("不支持的接收号码来源类型: " + receiveType);
        }

        // 手机号去重
        return items.stream()
                .collect(Collectors.toMap(
                        SmsSendTaskItem::getMobile,
                        item -> item,
                        (a, b) -> a
                ))
                .values().stream().collect(Collectors.toList());
    }

    private SmsSendTaskItem createItem(String mobile, String variableContent) {
        SmsSendTaskItem item = new SmsSendTaskItem();
        item.setMobile(mobile); // TypeHandler会自动加密
        item.setVariableContent(variableContent);
        item.setSendStatus("PENDING");
        item.setRetryCount(0);
        return item;
    }

    @Override
    public void cancel(Long id) {
        SmsSendTask task = getById(id);
        if (null == task) {
            throw new MyException("任务不存在");
        }
        // 定时任务取消
        if (!"IMMEDIATE".equals(task.getScheduleType())) {
            scheduleService.cancelJob(id);
        }
        task.setTaskStatus("CANCELED");
        updateById(task);
    }

    @Override
    public void pause(Long id) {
        SmsSendTask task = getById(id);
        if (null == task || !"IMMEDIATE".equals(task.getScheduleType())) {
            throw new MyException("仅定时任务可暂停");
        }
        scheduleService.pauseJob(id);
        task.setTaskStatus("CANCELED");
        updateById(task);
    }

    @Override
    public void resume(Long id) {
        SmsSendTask task = getById(id);
        if (null == task) {
            throw new MyException("任务不存在");
        }
        scheduleService.resumeJob(id);
        task.setTaskStatus("SENDING");
        updateById(task);
    }

    @Override
    public void delete(Long[] ids) {
        for (Long id : ids) {
            SmsSendTask task = getById(id);
            if (null != task && !("SENDING".equals(task.getTaskStatus()))) {
                // 取消定时Job(如有)
                if (!"IMMEDIATE".equals(task.getScheduleType())) {
                    try {
                        scheduleService.cancelJob(id);
                    } catch (Exception e) {
                        log.warn("删除任务时取消定时Job异常, id={}", id, e);
                    }
                }
                removeById(id);
            }
        }
    }

    @Override
    public void retryFailedItems(Long taskId) {
        // 将失败的明细状态重置为PENDING
        taskItemService.batchUpdateStatus(null, "PENDING", null);
        // 更新任务状态重新发送
        SmsSendTask task = getById(taskId);
        if (null != task) {
            task.setTaskStatus("SENDING");
            updateById(task);
            // TODO: 后续接入异步发送
        }
    }

    @Override
    public void updateFinalStatus(Long taskId) {
        SmsSendTask task = getById(taskId);
        if (null == task) {
            return;
        }
        int success = taskItemService.countByStatus(taskId, "SUCCESS");
        int fail = taskItemService.countByStatus(taskId, "FAIL");
        int pending = taskItemService.countByStatus(taskId, "PENDING");
        int sending = taskItemService.countByStatus(taskId, "SENDING");

        task.setSuccessCount(success);
        task.setFailCount(fail);

        if (pending == 0 && sending == 0) {
            if (fail == 0) {
                task.setTaskStatus("COMPLETED");
            } else if (success == 0) {
                task.setTaskStatus("CANCELED");
            } else {
                task.setTaskStatus("COMPLETED");
            }
            // 定时任务更新执行次数
            if (!"IMMEDIATE".equals(task.getScheduleType())) {
                task.setExecutedTimes((task.getExecutedTimes() == null ? 0 : task.getExecutedTimes()) + 1);
                if (ObjUtil.isNotNull(task.getTotalTimes()) && task.getExecutedTimes() >= task.getTotalTimes()) {
                    task.setTaskStatus("COMPLETED");
                    scheduleService.cancelJob(taskId);
                }
            }
        }
        updateById(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String testSendDirect(SmsTestSendDTO dto) {
        log.info("[测试发送] 保存测试数据, mobile={}, signName={}", dto.getTestMobile(), dto.getSignName());

        // 1. 构建并保存任务记录
        SmsSendTask task = new SmsSendTask();
        task.setAccount(dto.getAccount());
        task.setSignId(dto.getSignId());
        task.setSignName(dto.getSignName());
        task.setTemplateCode(dto.getTemplateCode());
        task.setContent(dto.getContent());
        // 根据是否传变量判断发送类型
        boolean isVariable = dto.getVariables() != null && !dto.getVariables().isEmpty();

        task.setTitle("测试发送-" + dto.getTestMobile() + (isVariable ? "(变量)" : ""));
        task.setScheduleType("IMMEDIATE");
        task.setSendType(isVariable ? SmsSendTypeEnum.VARIABLE.getCode() : SmsSendTypeEnum.NORMAL.getCode());
        task.setTotalCount(1);
        save(task);

        // 2. 构建并保存明细记录
        SmsSendTaskItem item = new SmsSendTaskItem();
        item.setTaskId(task.getId());
        item.setMobile(dto.getTestMobile());
        if (isVariable) {
            item.setVariableContent(JSONUtil.toJsonStr(dto.getVariables()));
        }
        item.setSendStatus("PENDING");
        taskItemService.save(item);

        log.info("[测试发送] 数据已保存, taskId={}, mobile={}", task.getId(), dto.getTestMobile());
        return "数据已保存, taskId: " + task.getId();
    }
}
