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
@Schema(description = "通道运营商表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_gateway_operator")
public class SmsGatewayOperator extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "通道编号")
    @TableId
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "移动状态：0-启用 1-禁用")
    private Integer statusCm;

    @Schema(description = "联通状态：0-启用 1-禁用")
    private Integer statusCu;

    @Schema(description = "电信状态：0-启用 1-禁用")
    private Integer statusCt;
}