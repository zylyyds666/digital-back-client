package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "分类选择VO")
@Data
public class SysCategorySelectVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "分类id")
    private String id;

    @Schema(description = "分类名称")
    private String name;
}