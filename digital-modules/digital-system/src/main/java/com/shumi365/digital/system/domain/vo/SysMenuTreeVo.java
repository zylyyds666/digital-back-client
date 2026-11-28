package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.constant.CommonConstant;

/**
 * @author qun
 */
@Schema(description = "菜单叔")
@Data
public class SysMenuTreeVo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "父菜单id，一级菜单为0")
    private Long parentId;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "权限标识")
    private String permission;

    @Schema(description = "类型: 1-菜单 2-按钮 3-链接")
    private Integer type;

    @Schema(description = "网页链接")
    private String url;

    @Schema(description = "前端组件")
    private String component;

    @Schema(description = "显示状态0显示 1隐藏")
    private Integer visible = CommonConstant.STATUS_NORMAL;

    @Schema(description = "菜单状态 0正常 1停用")
    private Integer status = CommonConstant.STATUS_NORMAL;

    @Schema(description = "图标")
    private String icon;

    @Schema(description = "排序值")
    private Integer sortNum;

    @Schema(description = "说明备注")
    private String remark;
}