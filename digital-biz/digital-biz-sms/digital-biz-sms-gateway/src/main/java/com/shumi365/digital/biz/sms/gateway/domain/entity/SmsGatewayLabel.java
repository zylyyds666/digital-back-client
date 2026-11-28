package com.shumi365.digital.biz.sms.gateway.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "通道标签表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_gateway_label")
public class SmsGatewayLabel extends BaseEntity {

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "标签")
    private String label;
}