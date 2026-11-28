package com.shumi365.digital.biz.sms.send.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Map;

@Schema(description = "短信测试发送参数")
@Data
public class SmsTestSendDTO {

    @Schema(description = "短信账号")
    @NotBlank(message = "短信账号不能为空")
    private String account;

    @Schema(description = "签名ID")
    @NotNull(message = "签名ID不能为空")
    private Long signId;

    @Schema(description = "签名名称")
    @NotBlank(message = "签名名称不能为空")
    private String signName;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "短信内容")
    @NotBlank(message = "短信内容不能为空")
    private String content;

    @Schema(description = "变量键值对(变量发送时使用, 如 {\"name\":\"张三\",\"code\":\"123456\"})")
    private Map<String, String> variables;

    @Schema(description = "测试手机号")
    @NotBlank(message = "测试手机号不能为空")
    private String testMobile;
}
