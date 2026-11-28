package com.shumi365.digital.biz.sms.account.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "账号标签表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account_label")
public class SmsAccountLabel extends BaseEntity {

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "标签")
    private String label;
}