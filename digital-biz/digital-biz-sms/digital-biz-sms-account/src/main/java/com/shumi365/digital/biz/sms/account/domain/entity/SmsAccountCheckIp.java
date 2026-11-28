package com.shumi365.digital.biz.sms.account.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "短信账号绑定ip表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account_check_ip")
public class SmsAccountCheckIp extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String ip;
}
