package com.shumi365.digital.biz.sms.send.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTask;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Schema(description = "短信群发任务分页查询")
@Data
public class SmsSendTaskPageQuery extends AbstractPageQuery<SmsSendTask> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "账号ID")
    private String account;

    @Schema(description = "任务标题")
    private String title;

    @Schema(description = "发送类型: NORMAL/VARIABLE")
    private String sendType;

    @Schema(description = "任务状态")
    private String taskStatus;

    @Schema(description = "定时类型")
    private String scheduleType;

    @Schema(description = "批次号")
    private String batchNo;

    @Schema(description = "发送内容(模糊)")
    private String content;

    @Schema(description = "开始时间")
    private Date startTime;

    @Schema(description = "结束时间")
    private Date endTime;

    @Override
    public LambdaQueryWrapper<SmsSendTask> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsSendTask> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjUtil.isNotNull(customerId), SmsSendTask::getCustomerId, customerId);
        queryWrapper.eq(ObjUtil.isNotNull(account), SmsSendTask::getAccount, account);
        queryWrapper.like(StrUtil.isNotBlank(title), SmsSendTask::getTitle, StrUtil.trim(title));
        queryWrapper.eq(StrUtil.isNotBlank(sendType), SmsSendTask::getSendType, sendType);
        queryWrapper.eq(StrUtil.isNotBlank(taskStatus), SmsSendTask::getTaskStatus, taskStatus);
        queryWrapper.eq(StrUtil.isNotBlank(scheduleType), SmsSendTask::getScheduleType, scheduleType);
        queryWrapper.like(StrUtil.isNotBlank(batchNo), SmsSendTask::getBatchNo, StrUtil.trim(batchNo));
        queryWrapper.like(StrUtil.isNotBlank(content), SmsSendTask::getContent, SmCryptoUtil.doSm4CbcEncrypt(StrUtil.trim(content)));
        if (ObjUtil.isNotNull(startTime)) {
            queryWrapper.ge(SmsSendTask::getCreateTime, startTime);
        }
        if (ObjUtil.isNotNull(endTime)) {
            queryWrapper.le(SmsSendTask::getCreateTime, endTime);
        }
        queryWrapper.orderByDesc(SmsSendTask::getCreateTime);
        return queryWrapper;
    }
}
