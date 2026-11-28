package com.shumi365.digital.core.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author qun
 */
@Schema(description = "地域")
@Data
public class AreaTreeVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "上级编码")
    private String parentCode;

    @Schema(description = "地域编码")
    private String areaCode;

    @Schema(description = "地域名称")
    private String areaName;

    @Schema(description = "子地域列表")
    private List<AreaTreeVo> children;
}