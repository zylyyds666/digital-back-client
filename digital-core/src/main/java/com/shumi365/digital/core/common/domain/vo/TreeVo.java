package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 树形结构VO
 */
@Data
@Accessors(chain = true)
public class TreeVo implements Serializable {

    @Schema(description = "key")
    private String key;

    @Schema(description = "value")
    private String value;

    @Schema(description = "子项")
    private List<TreeVo> children = new ArrayList<>();
}
