package com.shumi365.digital.biz.sms.core.router.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseIdAutoEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "文本短信路由签名分组表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value="text_sms_router_sign_group")
public class TextSmsRouterSignGroup extends BaseIdAutoEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "路由签名分组名称")
    private String routerSignGroupName;

    @Schema(description = "描述")
    private String remark;
}