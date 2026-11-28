package com.shumi365.digital.biz.sms.core.basic.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "文本短信账号号码红名单表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("text_sms_account_mobile_red")
public class TextSmsAccountMobileRed extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "唯一标识")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "客户Id")
    private Long customerId;;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "备注")
    private String remark;
}