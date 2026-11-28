package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 微信公众号配置
 */
@Schema(description = "微信公众号配置VO")
@Data
public class WxOfficialAccountsSetting implements Serializable {

    @Schema(description = "微信公众号唯一凭证，即 AppID，可在「微信公众平台 - 开发设置-基本配置-公众开发信息」页中获得")
    private String appid;

    @Schema(description = "微信公众号唯一凭证密钥，即 AppSecret，获取方式同 appid")
    private String secret;
}
