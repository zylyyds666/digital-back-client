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
@Schema(description = "账号配置表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account_config")
public class SmsAccountConfig extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    @TableId
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "签名类型：0-自定义 1-匹配签名 2-签名扩展对应 3-服务端设置签名扩展")
    private Integer signType;

    @Schema(description = "号码白名单：0-否 1-是")
    private Integer mobileWhiteStatus;

    @Schema(description = "携号转网状态：0-关闭 1-开启")
    private Integer npStatus;

    @Schema(description = "失败重发状态：0-关闭 1-开启")
    private Integer resendStatus;

    @Schema(description = "失败重发Id，当失败重发状态为1时必填")
    private Long resendId;

    @Schema(description = "关键词过滤状态：0-否 1-是")
    private Integer keywordStatus;

    @Schema(description = "关键词分组id，当关键词过滤状态为1时必填")
    private Long keywordGroupId;

    @Schema(description = "双签名拦截：0-否 1-是")
    private Integer doubleSignFlag;

    @Schema(description = "审核类型：0-进入审核 1-直接拦截")
    private Integer auditingType;
}