package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(description = "腾讯云COS存储配置VO")
@Data
public class SmsShumiSetting implements Serializable {

    @Schema(description = "账号")
    private String account;

    @Schema(description = "密钥")
    private String secretKey;

    @Schema(description = "短信签名")
    private String signName;

    @Schema(description = "地址")
    private String url;
}
