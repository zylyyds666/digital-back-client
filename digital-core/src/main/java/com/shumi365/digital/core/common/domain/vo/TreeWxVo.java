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
public class TreeWxVo implements Serializable {

    @Schema(description = "id")
    private String id;

    @Schema(description = "文本")
    private String text;

    @Schema(description = "子项")
    private List<TreeWxVo> children = new ArrayList<>();
}
