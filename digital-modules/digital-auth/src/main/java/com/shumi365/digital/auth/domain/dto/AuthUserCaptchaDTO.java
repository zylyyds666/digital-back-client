package com.shumi365.digital.auth.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ValidateUtil;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Schema(description = "获取手机验证码参数")
@Data
public class AuthUserCaptchaDTO {

    @Schema(description = "用户名")
    @NotBlank(message = "用户名不能为空")
    private String username;

    @Schema(description = "图片验证码")
    @NotBlank(message = "图片验证码不能为空")
    private String captchaCode;

    @Schema(description = "唯一标识")
    @NotBlank(message = "唯一标识不能为空")
    private String captchaCodeKey;

    /**
     * 检测参数
     *
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(username)) {
            throw new MyException("手机号不能为空");
        }

        if (StrUtil.isBlank(captchaCode)) {
            throw new MyException("图片验证码不能为空");
        }
        if (StrUtil.isBlank(captchaCodeKey)) {
            throw new MyException("唯一标识不能为空");
        }
    }
}
