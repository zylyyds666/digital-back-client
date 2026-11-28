package com.shumi365.digital.biz.sms.gateway.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "短信通道绑定ip表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_gateway_check_ip")
public class SmsGatewayCheckIp extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "ip")
    private String ip;
}
