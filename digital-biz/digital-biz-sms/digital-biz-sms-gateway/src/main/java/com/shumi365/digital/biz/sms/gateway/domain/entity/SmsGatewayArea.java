package com.shumi365.digital.biz.sms.gateway.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "通道地区表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_gateway_area")
public class SmsGatewayArea extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "地区类型：0-可用 1-屏蔽")
    private Integer areaType;

    @Schema(description = "区划代码")
    private String regionCode;
}