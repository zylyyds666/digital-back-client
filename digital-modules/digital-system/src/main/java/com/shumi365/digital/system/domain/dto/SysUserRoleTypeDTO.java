package com.shumi365.digital.system.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Schema(description = "设置用户角色类型")
@Data
public class SysUserRoleTypeDTO {

    @Schema(description = "用户id")
    @NotNull(message = "用户不能为空")
    private Long id;

    @Schema(description = "角色类型")
    @NotBlank(message = "角色类型不能为空")
    private String roleType;
}
