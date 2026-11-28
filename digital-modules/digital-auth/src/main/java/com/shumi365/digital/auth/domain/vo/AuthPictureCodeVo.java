package com.shumi365.digital.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 图片验证码VO
 */
@Schema(description = "图片验证码VO")
@Accessors(chain = true)
@Data
public class AuthPictureCodeVo {

    @Schema(description = "验证码图片，Base64")
    private String captchaCodeBase64;

    @Schema(description = "唯一标识")
    private String captchaCodeKey;
}
