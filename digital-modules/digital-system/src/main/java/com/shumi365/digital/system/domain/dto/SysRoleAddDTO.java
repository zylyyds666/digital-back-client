package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加角色参数
 */
@Schema(description = "添加角色参数")
@Data
public class SysRoleAddDTO {

    @Schema(description = "角色名称")
    @NotBlank(message = "角色名称不能为空")
    @Size(max = 20, message = "角色名称不能超过20个字")
    private String roleName;

    @Schema(description = "角色编码")
    @NotBlank(message = "角色编码不能为空")
    @Size(max = 50, message = "角色编码不能超过50个字")
    private String roleCode;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "备注")
    @Size(max = 100, message = "备注不能超过100个字")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(roleName)) {
            throw new MyException("角色名称不能为空");
        }
        if (roleName.length() > 20) {
            throw new MyException("角色名称不能超过20个字");
        }
        if (StrUtil.isBlank(roleCode)) {
            throw new MyException("角色编码不能为空");
        }
        if (roleCode.length() > 50) {
            throw new MyException("角色编码不能超过50个字");
        }
        if (StrUtil.isNotBlank(remark) && remark.length() > 100) {
            throw new MyException("备注不能超过100个字");
        }
    }
}
