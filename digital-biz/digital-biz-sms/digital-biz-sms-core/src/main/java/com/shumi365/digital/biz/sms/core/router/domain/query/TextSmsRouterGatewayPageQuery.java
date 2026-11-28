package com.shumi365.digital.biz.sms.core.router.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterGateway;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信路由通道分页查询")
@Data
public class TextSmsRouterGatewayPageQuery extends AbstractPageQuery<TextSmsRouterGateway> {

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

    @Schema(description = "描述")
    private String remark;

    @Override
    public LambdaQueryWrapper<TextSmsRouterGateway> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsRouterGateway> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(ObjUtil.isNotNull(routerId), TextSmsRouterGateway::getRouterId, routerId);
        queryWrapper.like(ObjUtil.isNotNull(routerStrategyId), TextSmsRouterGateway::getRouterStrategyId, routerStrategyId);
        queryWrapper.like(ObjUtil.isNotNull(supplierId), TextSmsRouterGateway::getSupplierId, supplierId);
        queryWrapper.like(StrUtil.isNotBlank(gateway), TextSmsRouterGateway::getGateway, StrUtil.trim(gateway));
        queryWrapper.like(ObjUtil.isNotNull(status), TextSmsRouterGateway::getStatus, status);
        queryWrapper.like(StrUtil.isNotBlank(remark), TextSmsRouterGateway::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(TextSmsRouterGateway::getCreateTime);

        return queryWrapper;
    }
}
