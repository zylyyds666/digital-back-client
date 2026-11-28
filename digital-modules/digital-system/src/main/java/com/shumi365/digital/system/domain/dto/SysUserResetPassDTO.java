package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 重置用户密码参数
 */
@Schema(description = "重置用户密码参数")
@Data
public class SysUserResetPassDTO {

    @Schema(description = "用户id")
    @NotNull(message = "密码不能为空")
    private Long id;

    @Schema(description = "密码，加密后的密码")
    @NotBlank(message = "密码不能为空")
    private String password;

    @Schema(description = "重复密码，加密后的密码")
    @NotBlank(message = "重复密码不能为空")
    private String rePassword;

    @Schema(description = "用户类型")
    @Hidden
    private Integer userType;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(id)) {
            throw new MyException("用户id不能为空");
        }
        if (StrUtil.isBlank(password)) {
            throw new MyException("密码不能为空");
        }
        if (StrUtil.isBlank(rePassword)) {
            throw new MyException("重复密码不能为空");
        }
    }
}
