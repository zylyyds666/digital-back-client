package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotNull;

/**
 * 添加角色权限参数
 */
@Schema(description = "添加角色权限参数")
@Data
public class SysRoleMenuAddDTO {

    @Schema(description = "角色id")
    @NotNull(message = "角色id不能为空")
    private Long roleId;

    @Schema(description = "菜单id")
    private Long[] menuIds;


    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(roleId)) {
            throw new MyException("角色id不能为空");
        }
    }
}
