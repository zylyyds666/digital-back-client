package com.shumi365.digital.msg.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.base.BaseEntity;

/**
 * @author qun
 */
@Schema(description = "短信签名")
@Data
@TableName("sms_sign")
public class SmsSign extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "短信平台key")
    private String smsKey;

    @Schema(description = "短信签名")
    private String signName;

    @Schema(description = "状态  0：启用 1：禁用")
    private Integer status = CommonConstant.STATUS_NORMAL;
}