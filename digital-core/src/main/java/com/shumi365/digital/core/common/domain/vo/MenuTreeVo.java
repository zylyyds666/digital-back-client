package com.shumi365.digital.core.common.domain.vo;

import cn.hutool.core.collection.ListUtil;
import com.shumi365.digital.core.common.constant.CommonConstant;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author qun
 */
@Data
@Accessors(chain = true)
public class MenuTreeVo {

    @Schema(description = "id")
    private Long id;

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

    @Schema(description = "图标")
    private String icon;

    @Schema(description = "权限")
    private String permission;

    @Schema(description = "显示状态0显示 1隐藏")
    private Integer visible = CommonConstant.STATUS_NORMAL;

    @Schema(description = "菜单状态 0正常 1停用")
    private Integer status = CommonConstant.STATUS_NORMAL;

    @Schema(description = "排序值")
    private Integer sortNum;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "子项")
    private List<MenuTreeVo> children = ListUtil.empty();
}
