package com.shumi365.digital.record.sms.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "短信定时记录")
@Data
@TableName(value="record_sms_time")
public class RecordSmsTime extends RecordSmsBase {
    private static final long serialVersionUID = 1L;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "发送状态：0-否 1-是")
    private Integer sendStatus;

    @Schema(description = "创建时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
}
