package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayOperator;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "文本短信通道运营商统计分页查询")
@Data
public class StatisticSmsGatewayOperatorPageQuery extends AbstractPageQuery<StatisticSmsGatewayOperator> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "运营商：0-未知 1-移动 2-联通 3-电信")
    private Integer operator;

    @Override
    public LambdaQueryWrapper<StatisticSmsGatewayOperator> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsGatewayOperator> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsGatewayOperator::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsGatewayOperator::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsGatewayOperator::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(ObjUtil.isNotNull(operator), StatisticSmsGatewayOperator::getOperator, operator);

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsGatewayOperator::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsGatewayOperator::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsGatewayOperator::getStatisticDate).orderByDesc(StatisticSmsGatewayOperator::getId);

        return queryWrapper;
    }
}
