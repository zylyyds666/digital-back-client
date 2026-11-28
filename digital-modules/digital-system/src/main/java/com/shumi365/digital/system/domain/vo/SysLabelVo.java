package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "标签")
@Data
public class SysLabelVo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "标签")
    private String label;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "备注")
    private String remark;
}
