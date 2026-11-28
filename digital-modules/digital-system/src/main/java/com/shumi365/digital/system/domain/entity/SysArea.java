package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "地域")
@Data
@TableName("sys_area")
public class SysArea extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "上级编码")
    private String parentCode;

    @Schema(description = "地域编码")
    private String areaCode;

    @Schema(description = "地域名称")
    private String areaName;

    @Schema(description = "地域级别")
    private Integer areaLevel;

    /************************非表字段************************************/
    @Schema(description = "上级地域名称")
    @TableField(exist = false)
    private String parentName;

}