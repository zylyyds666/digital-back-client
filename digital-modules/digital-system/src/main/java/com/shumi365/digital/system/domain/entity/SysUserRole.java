package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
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
@Schema(description = "用户角色")
@Data
@Accessors(chain = true)
@TableName("sys_user_role")
public class SysUserRole implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId
    @Schema(description = "唯一标识")
    private Long id = SnowFlakeUtil.nextId();

    @Schema(description = "用户唯一id")
    private Long userId;

    @Schema(description = "角色唯一id")
    private Long roleId;

    /***********************字段翻译************************/
    @Schema(description = "角色名")
    @TableField(exist = false)
    private String roleName;
}
