package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountProvince;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信客户省份统计分页查询")
@Data
public class StatisticSmsAccountProvincePageQuery extends AbstractPageQuery<StatisticSmsAccountProvince> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Override
    public LambdaQueryWrapper<StatisticSmsAccountProvince> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsAccountProvince> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsAccountProvince::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsAccountProvince::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsAccountProvince::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), StatisticSmsAccountProvince::getProvinceCode, StrUtil.trim(provinceCode));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsAccountProvince::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsAccountProvince::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsAccountProvince::getStatisticDate).orderByDesc(StatisticSmsAccountProvince::getId);

        return queryWrapper;
    }
}
