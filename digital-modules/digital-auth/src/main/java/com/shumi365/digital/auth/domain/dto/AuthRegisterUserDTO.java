package com.shumi365.digital.auth.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ValidateUtil;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

/**
 * 注册用户参数
 */
@Schema(description = "注册用户参数")
@Data
public class AuthRegisterUserDTO {

    @Schema(description = "手机号")
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = ValidateUtil.regMobile, message = "11位手机号格式不正确")
    private String mobile;

    @Schema(description = "密码，加密密码")
    private String password;

    @Schema(description = "用户类型：2求职者用户 3单位用户 4院校用户")
    @NotNull(message = "用户类型不能为空")
    private Integer userType;

    @Schema(description = "机构名称，当用户类型为单位和院校时必填")
    private String institutionName;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("手机号不能为空");
        }
        if (!ValidateUtil.isMobile(mobile)) {
            throw new MyException("11位手机号格式不正确");
        }
        if (ObjUtil.isNull(userType)) {
            throw new MyException("用户类型不能为空");
        }
    }

    /**
     * 检测参数
     * @param
     */
    public void validateUserTypeForBusiness() {
        UserTypeEnum.validateNotSystem(userType);
    }

    /**
     * 检测参数
     * @param
     */
    public void validateUserTypeForSystem() {
        UserTypeEnum.validateSystem(userType);
    }
}
