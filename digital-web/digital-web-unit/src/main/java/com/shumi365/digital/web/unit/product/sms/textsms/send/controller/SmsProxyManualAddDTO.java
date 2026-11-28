package com.shumi365.digital.web.unit.product.sms.textsms.send.controller;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 代发手机号手动添加请求DTO
 */
@Data
@Schema(description = "代发手机号手动添加")
public class SmsProxyManualAddDTO {

    @Schema(description = "手机号，多个用英文逗号分隔")
    private String mobiles;
}
