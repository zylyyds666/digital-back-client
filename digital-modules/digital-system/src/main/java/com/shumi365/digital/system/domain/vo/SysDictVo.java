package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntityVo;

/**
 * @author qun
 */
@Schema(description = "字典")
@Data
public class SysDictVo extends BaseEntityVo {

    private static final long serialVersionUID = 1L;

    @Schema(description = "字典类型")
    private String dictType;

    @Schema(description = "字典名称")
    private String dictName;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "排序值")
    private Integer sortNum;
}