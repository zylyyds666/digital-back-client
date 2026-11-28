package com.shumi365.digital.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 获取手机验证码VO
 */
@Schema(description = "获取手机验证码VO")
@Accessors(chain = true)
@Data
public class AuthPhoneCodeVo {

    @Schema(description = "唯一标识")
    private String captchaCodeKey;
}
