package com.shumi365.digital.biz.sms.gateway.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 * @since 2026-01-05
 */
@Schema(description = "通道cmpp表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_gateway_cmpp")
public class SmsGatewayCmpp extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "通道编号")
    @TableId
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "接入IP")
    private String accessIp;

    @Schema(description = "接入端口")
    private String accessPort;

    @Schema(description = "企业代码")
    private String spId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "密码")
    private String sharedSecret;

    @Schema(description = "业务标识")
    private String serviceId;

    @Schema(description = "服务代码")
    private String srcId;

    @Schema(description = "连接数")
    private int socketCount;

    @Schema(description = "最大速率")
    private int speed;
}