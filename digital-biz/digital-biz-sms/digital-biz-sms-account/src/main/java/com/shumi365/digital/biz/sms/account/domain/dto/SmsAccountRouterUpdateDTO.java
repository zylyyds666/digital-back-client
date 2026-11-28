package com.shumi365.digital.biz.sms.account.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 客户账号路由配置
 */
@Schema(description = "客户账号路由配置")
@Data
public class SmsAccountRouterUpdateDTO {
    @Schema(description = "客户账号")
    @NotNull(message = "客户账号不能为空")
    private String account;

    @Schema(description = "路由id")
    @NotNull(message = "路由Id不能为空")
    private Long routerId;
}
