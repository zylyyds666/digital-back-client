package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayProvince;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信通道省份统计分页查询")
@Data
public class StatisticSmsGatewayProvincePageQuery extends AbstractPageQuery<StatisticSmsGatewayProvince> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Override
    public LambdaQueryWrapper<StatisticSmsGatewayProvince> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsGatewayProvince> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsGatewayProvince::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsGatewayProvince::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsGatewayProvince::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), StatisticSmsGatewayProvince::getProvinceCode, StrUtil.trim(provinceCode));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsGatewayProvince::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsGatewayProvince::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsGatewayProvince::getStatisticDate).orderByDesc(StatisticSmsGatewayProvince::getId);

        return queryWrapper;
    }
}
