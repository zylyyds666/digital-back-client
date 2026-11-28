package com.shumi365.digital.biz.sms.register.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "客户实名资质补充文件表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value="sms_register_custom_qualification_attachment")
public class SmsRegisterCustomQualificationAttachment extends BaseEntity {

    private static final long serialVersionUID = 1L;
    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户实名资质id")
    private Long registerCustomerQualificationId;

    @Schema(description = "文件名")
    private String name;

    @Schema(description = "文件id")
    private Long fileId;

    @Schema(description = "大小")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long size;

    @Schema(description = "文件类型")
    private String type;

    @Schema(description = "路径")
    private String url;

}
