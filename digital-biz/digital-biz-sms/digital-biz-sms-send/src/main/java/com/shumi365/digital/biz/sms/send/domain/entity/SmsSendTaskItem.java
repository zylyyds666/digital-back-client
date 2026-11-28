package com.shumi365.digital.biz.sms.send.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.config.mybatisplus.CommonSm4CbcTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 短信群发任务明细(每个接收人一行)
 */
@Schema(description = "短信群发任务明细")
@Data
@TableName(value = "sms_send_task_item", autoResultMap = true)
public class SmsSendTaskItem {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "任务ID")
    private Long taskId;

    @Schema(description = "手机号(SM4加密)")
    @TableField(insertStrategy = FieldStrategy.IGNORED, updateStrategy = FieldStrategy.IGNORED, typeHandler = CommonSm4CbcTypeHandler.class)
    private String mobile;

    /** ========== 变量短信专用 ========== */
    @Schema(description = "变量内容JSON")
    private String variableContent;

    /** ========== 发送状态 ========== */
    @Schema(description = "发送状态: PENDING-待发送, SENDING-发送中, SUCCESS-成功, FAIL-失败, SKIP-跳过")
    private String sendStatus;

    @Schema(description = "失败原因")
    private String errorMsg;

    @Schema(description = "网关返回批次ID")
    private String gatewayBatchId;

    @Schema(description = "网关消息ID")
    private String gatewayMsgId;

    @Schema(description = "实际发送时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sendTime;

    @Schema(description = "重试次数")
    private Integer retryCount;

    /**************** 非表字段 ***************************/


    @TableField(exist = false)
    @Schema(description = "发送状态名称")
    private String sendStatusName;
}
