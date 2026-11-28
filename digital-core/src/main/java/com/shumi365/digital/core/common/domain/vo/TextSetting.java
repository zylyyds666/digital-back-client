package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(description = "文本配置VO")
@Data
public class TextSetting implements Serializable {

    @Schema(description = "内容")
    private String content;
}
