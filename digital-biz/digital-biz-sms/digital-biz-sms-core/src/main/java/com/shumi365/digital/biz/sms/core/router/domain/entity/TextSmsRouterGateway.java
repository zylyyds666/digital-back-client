package com.shumi365.digital.biz.sms.core.router.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseIdAutoEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "文本短信路由通道表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value="text_sms_router_gateway")
public class TextSmsRouterGateway extends BaseIdAutoEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "路由ID")
    private Long routerId;

    @Schema(description = "路由策略ID")
    private Long routerStrategyId;


    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "权重：1-100")
    private Integer weight;

    @Schema(description = "状态：0-开启 1-关闭")
    private Integer status;

    @Schema(description = "序号")
    private Integer sortNum;

    @Schema(description = "描述")
    private String remark;
}
