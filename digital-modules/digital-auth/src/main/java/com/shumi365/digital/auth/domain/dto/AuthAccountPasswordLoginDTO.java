package com.shumi365.digital.auth.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.AuthDeviceTypeEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 账号密码登录参数
 */
@Schema(description = "账号密码登录参数")
@Data
public class AuthAccountPasswordLoginDTO {

    @Schema(description = "用户名")
    @NotBlank(message = "用户名不能为空")
    private String username;

    @Schema(description = "密码，传递加密后的密码")
    @NotBlank(message = "密码不能为空")
    private String password;

    @Schema(description = "验证码")
    @NotBlank(message = "验证码不能为空")
    private String captchaCode;

    @Schema(description = "唯一标识")
    @NotBlank(message = "唯一标识不能为空")
    private String captchaCodeKey;

    @Schema(description = "设备类型：不填默认PC（pc端）、MINI（微信小程序）")
    private String deviceType;

    @Schema(description = "用户类型： 3单位用户 ")
    @NotNull(message = "用户类型不能为空")
    private Integer userType;



    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(username)) {
            throw new MyException("用户名不能为空");
        }
        if (StrUtil.isBlank(password)) {
            throw new MyException("密码不能为空");
        }
        if (StrUtil.isBlank(captchaCode)) {
            throw new MyException("验证码不能为空");
        }
        if (StrUtil.isBlank(captchaCodeKey)) {
            throw new MyException("唯一标识不能为空");
        }
        if (ObjUtil.isNull(deviceType)) {
            deviceType = AuthDeviceTypeEnum.PC.getValue();
        } else {
            AuthDeviceTypeEnum.validate(deviceType);
        }
        if (ObjUtil.isNull(userType)) {
            throw new MyException("用户类型不能为空");
        }
        UserTypeEnum.validate(userType);
    }
}
