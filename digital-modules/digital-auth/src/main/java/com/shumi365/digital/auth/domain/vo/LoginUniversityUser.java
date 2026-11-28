package com.shumi365.digital.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 登录用户实体类
 */
@Schema(description = "登录院校用户")
@Data
public class LoginUniversityUser extends LoginUser {

    @Schema(description = "院校id")
    private Long universityId;
}
