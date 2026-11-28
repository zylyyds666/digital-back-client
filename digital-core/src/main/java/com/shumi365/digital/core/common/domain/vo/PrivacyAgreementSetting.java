package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 隐私协议配置
 * @author qun
 */
@Accessors(chain = true)
@Data
public class PrivacyAgreementSetting implements Serializable {

    @Schema(description = "内容")
    private String content;
}
