package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountPort;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信客户端口统计分页查询")
@Data
public class StatisticSmsAccountPortPageQuery extends AbstractPageQuery<StatisticSmsAccountPort> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "服务代码")
    private String serviceCode;

    @Schema(description = "签名")
    private String signName;

    @Override
    public LambdaQueryWrapper<StatisticSmsAccountPort> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsAccountPort> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsAccountPort::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsAccountPort::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsAccountPort::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(serviceCode), StatisticSmsAccountPort::getServiceCode, StrUtil.trim(serviceCode));
        queryWrapper.eq(StrUtil.isNotBlank(signName), StatisticSmsAccountPort::getSignName, StrUtil.trim(signName));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsAccountPort::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsAccountPort::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsAccountPort::getStatisticDate).orderByDesc(StatisticSmsAccountPort::getId);

        return queryWrapper;
    }
}
