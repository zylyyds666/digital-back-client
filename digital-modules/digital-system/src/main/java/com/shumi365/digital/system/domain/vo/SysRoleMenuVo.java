package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author qun
 */
@Schema(description = "角色菜单")
@Data
@Accessors(chain = true)
public class SysRoleMenuVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单id")
    private Long menuId;
}