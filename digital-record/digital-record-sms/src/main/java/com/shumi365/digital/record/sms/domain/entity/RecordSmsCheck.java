package com.shumi365.digital.record.sms.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "短信审核记录")
@Data
@TableName(value="record_sms_check")
public class RecordSmsCheck extends RecordSmsBase {
    private static final long serialVersionUID = 1L;

    @Schema(description = "创建时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(description = "审核状态：0-待审核 1-通过 2-驳回")
    private Integer checkStatus;

    @Schema(description = "审核人")
    private Long checkBy;

    @Schema(description = "审核时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date checkTime;

    @Schema(description = "审核信息")
    private String checkMessage;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "发送状态：0-否 1-是")
    private Integer sendStatus;
}
