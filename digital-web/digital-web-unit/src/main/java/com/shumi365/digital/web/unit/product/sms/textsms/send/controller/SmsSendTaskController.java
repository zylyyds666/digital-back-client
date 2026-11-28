package com.shumi365.digital.web.unit.product.sms.textsms.send.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.send.domain.dto.SmsSendTaskAddDTO;
import com.shumi365.digital.biz.sms.send.domain.dto.SmsTestSendDTO;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsProxyMobile;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTask;
import com.shumi365.digital.biz.sms.send.domain.query.SmsSendTaskPageQuery;
import com.shumi365.digital.biz.sms.send.domain.vo.SmsSendTaskVO;
import com.shumi365.digital.biz.sms.send.service.ISmsProxyMobileService;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskService;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 短信群发任务管理接口(客户端)
 */
@Slf4j
@RestController
@Tag(name = "短信群发任务管理接口(客户端)")
@RequestMapping("/smsSend/task")
public class SmsSendTaskController {

    @Autowired
    private ISmsSendTaskService smsSendTaskService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Autowired
    private ISmsProxyMobileService smsProxyMobileService;

    /**
     * 获取当前登录用户的客户Id
     */
    private Long getCustomerId() {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        return sysUserPartner.getPartnerId();
    }

    @Operation(summary = "分页查询我的任务列表")
    @GetMapping("/page")
    public Result<PageVo<SmsSendTask>> page(SmsSendTaskPageQuery pageQuery) {
        pageQuery.setCustomerId(getCustomerId());
        return ResultUtil.data(smsSendTaskService.listByPage(pageQuery));
    }

    @Operation(summary = "任务详情")
    @GetMapping("/{id}")
    public Result<SmsSendTaskVO> detail(@PathVariable @NotNull Long id) {
        return ResultUtil.data(smsSendTaskService.detail(id));
    }

    @OperateLog(name = "创建短信发送任务", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "创建短信发送任务")
    @PostMapping
    public Result<Long> create(@RequestBody @Valid SmsSendTaskAddDTO addDTO) {
        // 通过uniqueKey从代发手机号表查询有效手机号
        if (addDTO.getUniqueKey() == null) {
            throw new MyException("缺少代发唯一标识，请先添加手机号");
        }
        if (StrUtil.isBlank(addDTO.getSendType())) {
            throw new MyException("发送类型不能为空");
        }
        LambdaQueryWrapper<SmsProxyMobile> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SmsProxyMobile::getUniqueKey, addDTO.getUniqueKey()).in(SmsProxyMobile::getStatus, "VALID", "DUPLICATE").select(SmsProxyMobile::getMobile, SmsProxyMobile::getVariableContent);

        List<SmsProxyMobile> proxyList = smsProxyMobileService.list(wrapper);
        if (proxyList.isEmpty()) {
            throw new MyException("该批次下没有有效的手机号");
        }



        // 变量文件模式：将 variableContent 解析为 variableDataList  手机号去重
        if ("VARIABLE".equals(addDTO.getSendType())) {
            List<Map<String, String>> variableDataList = new ArrayList<>();
            Set<String> seenMobiles = new HashSet<>();
            for (SmsProxyMobile proxy : proxyList) {
                if (StrUtil.isBlank(proxy.getMobile()) || StrUtil.isBlank(proxy.getVariableContent())) continue;
                if (!seenMobiles.add(proxy.getMobile())) continue;
                Map<String, String> varMap = JSONUtil.toBean(proxy.getVariableContent(), Map.class, false);
                varMap.put("mobile", proxy.getMobile());
                variableDataList.add(varMap);
            }
            addDTO.setVariableDataList(variableDataList);
        } else {
            List<String> mobileList = proxyList.stream().map(SmsProxyMobile::getMobile).filter(phone -> phone != null && !phone.isEmpty()).distinct().collect(java.util.stream.Collectors.toList());

            addDTO.setMobileList(mobileList);
        }

        Long taskId = smsSendTaskService.create(addDTO, getCustomerId());
        return ResultUtil.data(taskId);
    }

    @OperateLog(name = "取消任务", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "取消任务")
    @PutMapping("/cancel/{id}")
    public Result<Void> cancel(@PathVariable @NotNull Long id) {
        smsSendTaskService.cancel(id);
        return ResultUtil.success("取消成功");
    }

    @OperateLog(name = "暂停定时任务", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "暂停定时任务")
    @PutMapping("/pause/{id}")
    public Result<Void> pause(@PathVariable @NotNull Long id) {
        smsSendTaskService.pause(id);
        return ResultUtil.success("暂停成功");
    }

    @OperateLog(name = "恢复定时任务", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "恢复定时任务")
    @PutMapping("/resume/{id}")
    public Result<Void> resume(@PathVariable @NotNull Long id) {
        smsSendTaskService.resume(id);
        return ResultUtil.success("恢复成功");
    }

    @OperateLog(name = "删除任务", type = OperateLogTypeEnum.DELETE)
    @Operation(summary = "删除任务")
    @DeleteMapping("/{ids}")
    public Result<Void> delete(@PathVariable String ids) {
        String[] idArray = ids.split(",");
        Long[] longIds = new Long[idArray.length];
        for (int i = 0; i < idArray.length; i++) {
            longIds[i] = Long.parseLong(idArray[i]);
        }
        smsSendTaskService.delete(longIds);
        return ResultUtil.success("删除成功");
    }

    @OperateLog(name = "重试失败明细", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "重试失败的明细")
    @PutMapping("/retry/{taskId}")
    public Result<String> retry(@PathVariable @NotNull Long taskId) {
        smsSendTaskService.retryFailedItems(taskId);
        return ResultUtil.data("已提交重试");
    }

    @Operation(summary = "发送到测试手机")
    @PostMapping("/testSend")
    public Result<String> testSend(@RequestBody @Valid SmsTestSendDTO dto) {
        String result = smsSendTaskService.testSendDirect(dto);
        return ResultUtil.data(result);
    }
}
