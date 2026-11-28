package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayPort;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信通道端口统计分页查询")
@Data
public class StatisticSmsGatewayPortPageQuery extends AbstractPageQuery<StatisticSmsGatewayPort> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "服务代码")
    private String serviceCode;

    @Schema(description = "签名")
    private String signName;

    @Override
    public LambdaQueryWrapper<StatisticSmsGatewayPort> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsGatewayPort> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsGatewayPort::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsGatewayPort::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsGatewayPort::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(serviceCode), StatisticSmsGatewayPort::getServiceCode, StrUtil.trim(serviceCode));
        queryWrapper.eq(StrUtil.isNotBlank(signName), StatisticSmsGatewayPort::getSignName, StrUtil.trim(signName));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsGatewayPort::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsGatewayPort::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsGatewayPort::getStatisticDate).orderByDesc(StatisticSmsGatewayPort::getId);

        return queryWrapper;
    }
}
