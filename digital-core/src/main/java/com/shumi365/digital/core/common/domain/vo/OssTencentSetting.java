package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(description = "腾讯云COS存储配置VO")
@Data
public class OssTencentSetting implements Serializable {

    @Schema(description = "accessKey")
    private String accessKey;

    @Schema(description = "secretKey")
    private String secretKey;

    @Schema(description = "http")
    private String http;

    @Schema(description = "endpoint域名")
    private String endpoint;

    @Schema(description = "bucket空间")
    private String bucket;

    @Schema(description = "bucket存储区域")
    private String bucketRegion;
}
