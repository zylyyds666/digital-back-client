package com.shumi365.digital.biz.sms.account.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "账号地区表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account_area")
public class SmsAccountArea extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "地区类型：0-可用 1-屏蔽")
    private Integer areaType;

    @Schema(description = "区划代码")
    private String regionCode;
}