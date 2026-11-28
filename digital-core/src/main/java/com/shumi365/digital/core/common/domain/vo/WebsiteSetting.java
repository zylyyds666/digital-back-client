package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(description = "网站配置VO")
@Data
public class WebsiteSetting implements Serializable {

    @Schema(description = "网站Logo")
    private String websiteLogo;

    @Schema(description = "网站名称")
    private String websiteName;

    @Schema(description = "网址")
    private String websiteUrl;

    @Schema(description = "网站版本")
    private String websiteVersion;

    @Schema(description = "META关键词")
    private String metaKeywords;

    @Schema(description = "META描述")
    private String metaDesc;

    @Schema(description = "版权信息")
    private String copyright;
}
