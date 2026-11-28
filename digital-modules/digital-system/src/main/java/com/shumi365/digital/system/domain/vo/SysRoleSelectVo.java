package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "角色选择VO")
@Data
public class SysRoleSelectVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "角色id")
    private String id;

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色编码")
    private String roleCode;

    @Schema(description = "排序")
    private Integer sortNum;
}
