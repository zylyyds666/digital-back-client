package com.shumi365.digital.auth.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;

/**
 * 修改密码参数
 */
@Schema(description = "修改密码参数")
@Data
public class AuthUpdatePasswordDTO {

    @Schema(description = "旧密码，加密密码")
    @NotBlank(message = "旧密码不能为空")
    private String password;

    @Schema(description = "新密码，加密密码")
    @NotBlank(message = "新密码不能为空")
    private String newPassword;

    @Schema(description = "重复新密码，加密密码")
    @NotBlank(message = "重复新密码不能为空")
    private String reNewPassword;

    @Schema(description = "用户id")
    @Hidden
    private Long userId;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(password)) {
            throw new MyException("旧密码不能为空");
        }
        if (StrUtil.isBlank(newPassword)) {
            throw new MyException("新密码不能为空");
        }
        if (StrUtil.isBlank(reNewPassword)) {
            throw new MyException("重复新密码不能为空");
        }
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户id不能为空");
        }
    }
}
