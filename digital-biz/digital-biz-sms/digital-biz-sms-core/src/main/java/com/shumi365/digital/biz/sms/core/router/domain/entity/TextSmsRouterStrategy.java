package com.shumi365.digital.biz.sms.core.router.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseIdAutoEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "文本短信路由策略表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "text_sms_router_strategy")
public class TextSmsRouterStrategy extends BaseIdAutoEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "路由Id")
    private Long routerId;

    @Schema(description = "策略名称")
    private String strategyName;

    @Schema(description = "验证码：0-否 1-是")
    private Integer captchaFlag;

    @Schema(description = "地区代码，多个英文逗号分隔")
    private String areaCode;

    @Schema(description = "路由签名分组ID")
    private Long routerSignGroupId;

    @Schema(description = "描述")
    private String remark;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;

    @Schema(description = "排序值")
    private Integer sortNum;

    @Schema(description = "状态：0-启用 1-禁用")
    private Integer status;

    @Schema(description = "策略：0-拒绝 1-允许")
    private Integer allowFlag;

    @TableField(exist = false)
    @Schema(description = "地区代码，多个英文逗号分隔")
    private String areaCodeName;

    @TableField(exist = false)
    @Schema(description = "通道数")
    private Long gatewayCount;
}
