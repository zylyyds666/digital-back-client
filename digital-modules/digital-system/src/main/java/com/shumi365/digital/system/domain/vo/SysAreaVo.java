package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "地域")
@Data
public class SysAreaVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "上级编码")
    private String parentCode;

    @Schema(description = "地域编码")
    private String areaCode;

    @Schema(description = "地域名称")
    private String areaName;

    @Schema(description = "地域级别")
    private Integer areaLevel;

    @Schema(description = "上级编码名称")
    private Long parentName;
}