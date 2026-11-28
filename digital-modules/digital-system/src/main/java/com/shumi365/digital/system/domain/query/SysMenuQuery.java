package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.system.domain.entity.SysMenu;

@Schema(description = "菜单查询")
@Data
@Accessors(chain = true)
public class SysMenuQuery {

    @Schema(description = "父菜单id，一级菜单为0")
    private Long parentId;

    @Schema(description = "类型: 1-菜单 2-按钮 3-链接")
    private Integer type;

    @Schema(description = "菜单名称")
    private String title;

    @Schema(description = "路由名称（需保持和前端对应的vue文件中的name保持一致defineOptions方法中设置的name）")
    private String name;

    @Schema(description = "组件路径（对应前端项目view文件夹中的路径）或者网页链接")
    private String path;

    @Schema(description = "前端组件")
    private String component;

    @Schema(description = "权限标识")
    private String permission;

    @Schema(description = "显示状态0显示 1隐藏")
    private Integer visible;

    @Schema(description = "菜单状态 0正常 1停用")
    private Integer status;

    @Schema(description = "说明备注")
    private String remark;

    @Schema(description = "角色id")
    private Long roleId;

    @Schema(description = "用户id")
    private Long userId;

    public LambdaQueryWrapper toLambdaQueryWrapper() {
        LambdaQueryWrapper<SysMenu> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(parentId), SysMenu::getParentId, parentId);
        queryWrapper.eq(ObjUtil.isNotNull(type), SysMenu::getType, type);
        queryWrapper.like(StrUtil.isNotBlank(title), SysMenu::getTitle, StrUtil.trim(title));
        queryWrapper.like(StrUtil.isNotBlank(name), SysMenu::getName, StrUtil.trim(name));
        queryWrapper.like(StrUtil.isNotBlank(path), SysMenu::getPath, StrUtil.trim(path));
        queryWrapper.like(StrUtil.isNotBlank(component), SysMenu::getComponent, StrUtil.trim(component));
        queryWrapper.like(StrUtil.isNotBlank(permission), SysMenu::getPermission, StrUtil.trim(permission));
        queryWrapper.eq(ObjUtil.isNotNull(visible), SysMenu::getVisible, visible);
        queryWrapper.eq(ObjUtil.isNotNull(status), SysMenu::getStatus, status);
        queryWrapper.like(StrUtil.isNotBlank(remark), SysMenu::getRemark, StrUtil.trim(remark));

        queryWrapper.apply(ObjUtil.isNotNull(roleId), "id in (select menu_id from sys_role_menu where role_id={0})", roleId);
        queryWrapper.apply(ObjUtil.isNotNull(userId), "id in (select menu_id from sys_role_menu where role_id in (select role_id from sys_user_role where user_id={0}))", userId);

        queryWrapper.orderByAsc(SysMenu::getSortNum).orderByDesc(SysMenu::getParentId).orderByAsc(SysMenu::getCreateTime);

        return queryWrapper;
    }
}
