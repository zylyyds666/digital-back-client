package com.shumi365.digital.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 登录用户实体类
 */
@Schema(description = "登录单位用户")
@Data
public class LoginUnitUser extends LoginUser {

    @Schema(description = "单位id")
    private Long unitId;
}
