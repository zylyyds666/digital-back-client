package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.common.enums.MenuTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 添加菜单参数
 */
@Schema(description = "添加菜单参数")
@Data
public class SysMenuAddDTO {

    @Schema(description = "父菜单id，一级菜单为0")
    @NotNull(message = "父菜单称不能为空")
    private Long parentId;

    @Schema(description = "菜单类型: 1-菜单 2-按钮 3-链接")
    @NotNull(message = "菜单类型不能为空")
    private Integer type;

    @Schema(description = "菜单名称")
    @NotBlank(message = "菜单名称不能为空")
    @Size(max = 20, message = "菜单名称长度不能超过20字")
    private String title;

    @Schema(description = "路由名称")
    @Size(max = 50, message = "路由名称长度不能超过50字")
    private String name;

    @Schema(description = "组件路径（对应前端项目view文件夹中的路径）或者网页链接")
    @Size(max = 100, message = "组件路径长度不能超过200字")
    private String path;

    @Schema(description = "权限标识")
    @Size(max = 100, message = "权限标识长度不能超过100字")
    private String permission;

    @Schema(description = "前端组件")
    @Size(max = 100, message = "前端组件长度不能超过100字")
    private String component;

    @Schema(description = "图标")
    @Size(max = 100, message = "图标长度不能超过100字")
    private String icon;

    @Schema(description = "显示状态0显示 1隐藏")
    private Integer visible = CommonConstant.STATUS_NORMAL;

    @Schema(description = "菜单状态 0正常 1停用")
    private Integer status = CommonConstant.STATUS_NORMAL;

    @Schema(description = "排序值")
    private Integer sortNum;

    @Schema(description = "备注")
    @Size(max = 100, message = "备注不能超过100个字")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(parentId)) {
            parentId = 0L;
        }
        if (ObjUtil.isNull(type)) {
            throw new MyException("菜单类型不能为空");
        }
        MenuTypeEnum.validate(type);
        if (ObjUtil.equal(MenuTypeEnum.MENU.getValue(), type)) {
            if (StrUtil.isBlank(name)) {
                throw new MyException("路由名称不能为空");
            }
            if (StrUtil.isBlank(path)) {
                throw new MyException("组件路径不能为空");
            }
        } else if (ObjUtil.equal(MenuTypeEnum.BUTTON.getValue(), type)) {
            if (StrUtil.isBlank(permission)) {
                throw new MyException("权限标识不能为空");
            }
            if (permission.length() > 100) {
                throw new MyException("权限标识长度不能超过100字");
            }
            name = "";
            path = "";
        } else if (ObjUtil.equal(MenuTypeEnum.URL.getValue(), type)) {
            permission = "";
            if (StrUtil.isBlank(path)) {
                throw new MyException("组件路径不能为空");
            }
        }
        if (StrUtil.isBlank(title)) {
            throw new MyException("菜单名称不能为空");
        }
        if (title.length() > 20) {
            throw new MyException("菜单名称长度不能超过20字");
        }
        if (StrUtil.isNotBlank(name) && name.length() > 50) {
            throw new MyException("路由名称长度不能超过50字");
        }
        if (StrUtil.isNotBlank(path) && path.length() > 100) {
            throw new MyException("组件路径长度不能超过100字");
        }
        if (StrUtil.isNotBlank(component) && component.length() > 100) {
            throw new MyException("前端组件长度不能超过100字");
        }
        if (StrUtil.isNotBlank(icon) && icon.length() > 100) {
            throw new MyException("图标长度不能超过100字");
        }
        if (StrUtil.isNotBlank(remark) && remark.length() > 100) {
            throw new MyException("备注不能超过100个字");
        }
    }
}
