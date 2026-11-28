package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "角色")
@Data
@TableName("sys_role")
public class SysRole extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色编码")
    private String roleCode;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "备注")
    private String remark;
}
