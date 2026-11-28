package com.shumi365.digital.record.sms.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "短信提交记录")
@Data
@TableName(value="record_sms_submit")
public class RecordSmsSubmit extends RecordSmsBase {
    private static final long serialVersionUID = 1L;

    @Schema(description = "提交IP")
    private String ip;

    @Schema(description = "分区字段")
    private String mmdd;

    @Schema(description = "终端号码")
    private String destNumber;

    @Schema(description = "返回通道")
    private String returnGateway;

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

    @Schema(description = "返回延迟，单位毫秒")
    private Long returnDelay;
}
