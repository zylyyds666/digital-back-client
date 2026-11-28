package com.shumi365.digital.biz.sms.account.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "账号频率表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account_frequency")
public class SmsAccountFrequency extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    @TableId
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "名称")
    private String frequencyName;

    @Schema(description = "时间间隔（秒）")
    private int secondInterval;

    @Schema(description = "限制条数")
    private int frequencyNum;
}