package com.shumi365.digital.msg.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.base.BaseEntity;

/**
 * @author qun
 */
@Schema(description = "短信平台")
@Data
@TableName("sms_platform")
public class SmsPlatform extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "短信平台类型")
    private String platformType;

    @Schema(description = "短信平台key")
    private String smsKey;

    @Schema(description = "短信平台名称")
    private String smsName;

    @Schema(description = "短信应用ID，如：腾讯云等需要")
    private String appId;

    @Schema(description = "账号")
    private String accessKey;

    @Schema(description = "密码")
    private String secretKey;

    @Schema(description = "访问地址")
    private String url;

    @Schema(description = "状态  0：启用 1：禁用")
    private Integer status = CommonConstant.STATUS_NORMAL;
}