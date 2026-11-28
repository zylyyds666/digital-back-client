package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;

/**
 * 添加用户参数
 */
@Schema(description = "添加用户参数")
@Data
public class SysUserAddDTO extends SysUserBaseDTO {

    @Schema(description = "密码")
    @NotBlank(message = "密码不能为空")
    private String password;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(password)) {
            throw new MyException("密码不能为空");
        }

        super.validate();
    }
}
