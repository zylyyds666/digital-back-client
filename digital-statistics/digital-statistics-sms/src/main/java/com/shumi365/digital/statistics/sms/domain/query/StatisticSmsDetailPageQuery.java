package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetail;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信明细统计分页查询")
@Data
public class StatisticSmsDetailPageQuery extends AbstractPageQuery<StatisticSmsDetail> {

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

    @Override
    public LambdaQueryWrapper<StatisticSmsDetail> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsDetail> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsDetail::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsDetail::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsDetail::getAccount, StrUtil.trim(account));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsDetail::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsDetail::getGateway, StrUtil.trim(gateway));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsDetail::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsDetail::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsDetail::getStatisticDate).orderByDesc(StatisticSmsDetail::getId);

        return queryWrapper;
    }
}
