package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntityVo;

/**
 * @author qun
 */
@Schema(description = "分类")
@Data
public class SysCategoryVo extends BaseEntityVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "状态：0正常 1禁用")
    private Integer status;

    @Schema(description = "排序值")
    private Integer sortNum;
}