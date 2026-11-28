package com.shumi365.digital.msg.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author qun
 */
@Data
@Accessors(chain = true)
public class SmsSetting implements Serializable {

    @Schema(description = "服务商")
    private String platformType;

    @Schema(description = "短信平台标识")
    private String smsKey;
}
