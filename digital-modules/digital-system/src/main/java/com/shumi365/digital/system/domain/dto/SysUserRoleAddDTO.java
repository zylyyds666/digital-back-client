package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.shumi365.digital.core.common.exception.MyException;

/**
 * 添加用户角色参数
 */
@Schema(description = "添加用户角色参数")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysUserRoleAddDTO {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "角色id")
    private Long[] roleId;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户id不能为空");
        }
    }
}
