package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author qun
 */
@Data
public class VaptchaSetting implements Serializable {

    @Schema(description = "vid")
    private String vid;

    @Schema(description = "secretKey")
    private String secretKey;

    @Schema(description = "场景")
    private String scene;

    @Schema(description = "是否改变secretkey")
    private Boolean changed;
}
