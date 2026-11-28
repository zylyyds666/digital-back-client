package com.shumi365.digital.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 获取微信小程序登录码VO
 */
@Schema(description = "获取微信小程序登录码VO")
@Accessors(chain = true)
@Data
public class AuthLoginQRCodeVo {

    @Schema(description = "uuid，随机字符串")
    private String uuid;

    @Schema(description = "图片base64")
    private String base64;
}
