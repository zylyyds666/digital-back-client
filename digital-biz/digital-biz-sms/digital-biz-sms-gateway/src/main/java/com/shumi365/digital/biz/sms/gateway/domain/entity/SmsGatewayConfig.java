package com.shumi365.digital.biz.sms.gateway.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "通道配置表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_gateway_config")
public class SmsGatewayConfig extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "通道编号")
    @TableId
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;
}