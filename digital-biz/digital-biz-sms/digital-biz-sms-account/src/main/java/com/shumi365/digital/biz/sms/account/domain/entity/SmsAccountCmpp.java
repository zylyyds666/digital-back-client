package com.shumi365.digital.biz.sms.account.domain.entity;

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
@Schema(description = "账号cmpp表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account_cmpp")
public class SmsAccountCmpp extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    @TableId
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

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