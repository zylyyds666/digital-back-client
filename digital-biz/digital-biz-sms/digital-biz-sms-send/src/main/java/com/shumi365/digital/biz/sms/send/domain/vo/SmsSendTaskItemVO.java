package com.shumi365.digital.biz.sms.send.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 短信群发任务明细VO
 */
@Schema(description = "短信群发任务明细")
@Data
public class SmsSendTaskItemVO {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "任务ID")
    private Long taskId;

    @Schema(description = "手机号(已解密)")
    private String mobile;

    @Schema(description = "变量内容JSON")
    private String variableContent;

    @Schema(description = "发送状态: PENDING/SENDING/SUCCESS/FAIL/SKIP")
    private String sendStatus;

    @Schema(description = "发送状态描述")
    private String sendStatusLabel;

    @Schema(description = "失败原因")
    private String errorMsg;

    @Schema(description = "网关消息ID")
    private String gatewayMsgId;

    @Schema(description = "实际发送时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sendTime;
}
