package com.shumi365.digital.biz.sms.core.router.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseIdAutoEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Schema(description = "文本短信路由签名分组签名表")
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName(value="text_sms_router_sign_group_sign")
public class TextSmsRouterSignGroupSign extends BaseIdAutoEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "路由签名分组ID")
    private Long routerSignGroupId;

    @Schema(description = "签名")
    private String signName;
}