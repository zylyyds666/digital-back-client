package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountOperator;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信客户运营商统计分页查询")
@Data
@EqualsAndHashCode(callSuper = true)
public class StatisticSmsAccountOperatorPageQuery extends AbstractPageQuery<StatisticSmsAccountOperator> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "运营商：0-未知 1-移动 2-联通 3-电信")
    private Integer operator;

    @Override
    public LambdaQueryWrapper<StatisticSmsAccountOperator> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsAccountOperator> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsAccountOperator::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsAccountOperator::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsAccountOperator::getAccount, StrUtil.trim(account));
        queryWrapper.eq(ObjUtil.isNotNull(operator), StatisticSmsAccountOperator::getOperator, operator);

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsAccountOperator::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsAccountOperator::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsAccountOperator::getStatisticDate).orderByDesc(StatisticSmsAccountOperator::getId);

        return queryWrapper;
    }
}
