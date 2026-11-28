package com.shumi365.digital.core.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author qun
 */
@Schema(description = "地域")
@Data
@Accessors(chain = true)
public class AreaVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "地域编码")
    private String areaCode;

    @Schema(description = "地域名称")
    private String areaName;
}