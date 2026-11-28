package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewaySign;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信通道签名统计分页查询")
@Data
public class StatisticSmsGatewaySignPageQuery extends AbstractPageQuery<StatisticSmsGatewaySign> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "签名")
    private String signName;

    @Override
    public LambdaQueryWrapper<StatisticSmsGatewaySign> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsGatewaySign> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsGatewaySign::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsGatewaySign::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsGatewaySign::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(signName), StatisticSmsGatewaySign::getSignName, StrUtil.trim(signName));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsGatewaySign::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsGatewaySign::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsGatewaySign::getStatisticDate).orderByDesc(StatisticSmsGatewaySign::getId);

        return queryWrapper;
    }
}
