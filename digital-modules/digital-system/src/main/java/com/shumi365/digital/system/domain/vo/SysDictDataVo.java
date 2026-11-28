package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntityVo;

/**
 * @author qun
 */
@Schema(description = "字典数据")
@Data
public class SysDictDataVo extends BaseEntityVo {

    private static final long serialVersionUID = 1L;

    @Schema(description = "字典ID")
    private Long dictId;

    @Schema(description = "字典类型")
    private String dictType;

    @Schema(description = "字典标签")
    private String dictLabel;

    @Schema(description = "字典键值")
    private String dictValue;

    @Schema(description = "是否启用 0启用 1停用")
    private Integer status;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "排序值")
    private Integer sortNum;
}