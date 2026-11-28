package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.common.utils.SnowFlakeUtil;

import java.io.Serializable;

/**
 * @author qun
 */
@Schema(description = "角色菜单")
@Data
@Accessors(chain = true)
@TableName("sys_role_menu")
public class SysRoleMenu implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    @Schema(description = "唯一标识")
    private Long id = SnowFlakeUtil.nextId();

    @Schema(description = "角色id")
    private Long roleId;

    @Schema(description = "菜单id")
    private Long menuId;
}