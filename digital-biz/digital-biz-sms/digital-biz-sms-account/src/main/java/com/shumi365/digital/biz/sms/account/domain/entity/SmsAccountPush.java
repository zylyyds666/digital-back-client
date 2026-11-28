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
@Schema(description = "账号推送表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account_push")
public class SmsAccountPush extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    @TableId
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "推送状态报告状态：0-启用 1-禁用")
    private Integer pushReportStatus;

    @Schema(description = "推送上行状态：0-启用 1-禁用")
    private Integer pushMoStatus;

    @Schema(description = "推送签名审核状态：0-启用 1-禁用")
    private Integer pushSignStatus;

    @Schema(description = "推送模板审核状态：0-启用 1-禁用")
    private Integer pushTemplateStatus;

    @Schema(description = "推送类型：")
    private String pushType;

    @Schema(description = "推送状态报告地址")
    private String pushReportUrl;

    @Schema(description = "推送上行地址")
    private String pushMoUrl;

    @Schema(description = "推送签名审核地址")
    private String pushSignUrl;

    @Schema(description = "推送模板审核地址")
    private String pushTemplateUrl;

    @Schema(description = "推送状态报告接入码类型：0-标准 携带平台接入码 1-扩展 不携带平台接入码 2-透传")
    private Integer destReportType;

    @Schema(description = "推送上行接入码类型：0-标准 携带平台接入码 1-扩展 不携带平台接入码 2-透传")
    private Integer destMoType;
}