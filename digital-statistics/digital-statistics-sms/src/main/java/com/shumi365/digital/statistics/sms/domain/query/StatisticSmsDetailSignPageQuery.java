package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailSign;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信明细签名统计分页查询")
@Data
public class StatisticSmsDetailSignPageQuery extends AbstractPageQuery<StatisticSmsDetailSign> {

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

    @Schema(description = "签名")
    private String signName;

    @Override
    public LambdaQueryWrapper<StatisticSmsDetailSign> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsDetailSign> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsDetailSign::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsDetailSign::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsDetailSign::getAccount, StrUtil.trim(account));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsDetailSign::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsDetailSign::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(signName), StatisticSmsDetailSign::getSignName, StrUtil.trim(signName));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsDetailSign::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsDetailSign::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsDetailSign::getStatisticDate).orderByDesc(StatisticSmsDetailSign::getId);

        return queryWrapper;
    }
}
