package com.shumi365.digital.record.sms.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "短信发送记录")
@Data
@TableName(value="record_sms_send")
public class RecordSmsSend extends RecordSmsBase {
    private static final long serialVersionUID = 1L;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "通道批次ID")
    private String gatewayBatchId;

    @Schema(description = "通道模板编号")
    private String gatewayTemplateCode;

    @Schema(description = "通道服务代码")
    private String gatewayServiceCode;

    @Schema(description = "通道长短信PID")
    private Integer gatewayTpPid;

    @Schema(description = "发送状态：0-成功 1-失败")
    private Integer sendStatus;

    @Schema(description = "发送时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sendTime;

    @Schema(description = "发送延迟，单位毫秒")
    private Long sendDelay;

    @Schema(description = "分区字段")
    private String mmdd;

    @Schema(description = "终端号码")
    private String destNumber;

    @Schema(description = "返回状态：0-成功 1-失败 2-未知")
    private Integer returnFlag;

    @Schema(description = "返回状态码")
    private String returnStatus;

    @Schema(description = "返回说明")
    private String returnMsg;

    @Schema(description = "返回时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date returnTime;

    @Schema(description = "返回延迟，单位秒")
    private Long returnDelay;

}
