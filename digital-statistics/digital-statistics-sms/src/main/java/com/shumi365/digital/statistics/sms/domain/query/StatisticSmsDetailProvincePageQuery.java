package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailProvince;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信明细省份统计分页查询")
@Data
public class StatisticSmsDetailProvincePageQuery extends AbstractPageQuery<StatisticSmsDetailProvince> {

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

    @Schema(description = "省份代码")
    private String provinceCode;

    @Override
    public LambdaQueryWrapper<StatisticSmsDetailProvince> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsDetailProvince> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsDetailProvince::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsDetailProvince::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsDetailProvince::getAccount, StrUtil.trim(account));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsDetailProvince::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsDetailProvince::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), StatisticSmsDetailProvince::getProvinceCode, StrUtil.trim(provinceCode));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsDetailProvince::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsDetailProvince::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsDetailProvince::getStatisticDate).orderByDesc(StatisticSmsDetailProvince::getId);

        return queryWrapper;
    }
}
