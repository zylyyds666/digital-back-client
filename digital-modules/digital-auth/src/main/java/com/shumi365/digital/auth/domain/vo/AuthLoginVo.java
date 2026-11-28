package com.shumi365.digital.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 登录结果VO
 */
@Schema(description = "登录结果VO")
@Accessors(chain = true)
@Data
public class AuthLoginVo {

    @Schema(description = "token")
    private String token;
}
