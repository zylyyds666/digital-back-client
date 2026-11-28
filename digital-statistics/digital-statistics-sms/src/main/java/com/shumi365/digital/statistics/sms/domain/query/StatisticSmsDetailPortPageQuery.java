package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailPort;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信明细端口统计分页查询")
@Data
public class StatisticSmsDetailPortPageQuery extends AbstractPageQuery<StatisticSmsDetailPort> {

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

    @Schema(description = "服务代码")
    private String serviceCode;

    @Schema(description = "签名")
    private String signName;

    @Override
    public LambdaQueryWrapper<StatisticSmsDetailPort> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsDetailPort> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsDetailPort::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsDetailPort::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsDetailPort::getAccount, StrUtil.trim(account));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsDetailPort::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsDetailPort::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(serviceCode), StatisticSmsDetailPort::getServiceCode, StrUtil.trim(serviceCode));
        queryWrapper.eq(StrUtil.isNotBlank(signName), StatisticSmsDetailPort::getSignName, StrUtil.trim(signName));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsDetailPort::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsDetailPort::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsDetailPort::getStatisticDate).orderByDesc(StatisticSmsDetailPort::getId);

        return queryWrapper;
    }
}
