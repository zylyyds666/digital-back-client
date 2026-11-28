package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailOperator;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信明细运营商统计分页查询")
@Data
public class StatisticSmsDetailOperatorPageQuery extends AbstractPageQuery<StatisticSmsDetailOperator> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "运营商：0-未知 1-移动 2-联通 3-电信")
    private Integer operator;

    @Override
    public LambdaQueryWrapper<StatisticSmsDetailOperator> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsDetailOperator> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsDetailOperator::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsDetailOperator::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsDetailOperator::getAccount, StrUtil.trim(account));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsDetailOperator::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsDetailOperator::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(ObjUtil.isNotNull(operator), StatisticSmsDetailOperator::getOperator, operator);

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsDetailOperator::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsDetailOperator::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsDetailOperator::getStatisticDate).orderByDesc(StatisticSmsDetailOperator::getId);

        return queryWrapper;
    }
}
