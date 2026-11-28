package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "产品表")
@Data
@TableName("sys_product")
public class SysProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "上级代码")
    private String parentCode;

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "产品名称")
    private String productName;

    @Schema(description = "产品级别")
    private Integer productLevel;

    @Schema(description = "排序")
    private Integer sortNum;

    /************************非表字段************************************/
    @Schema(description = "上级产品名称")
    @TableField(exist = false)
    private String parentName;

}