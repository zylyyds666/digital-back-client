package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountSign;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信客户签名统计分页查询")
@Data
public class StatisticSmsAccountSignPageQuery extends AbstractPageQuery<StatisticSmsAccountSign> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "签名")
    private String signName;

    @Override
    public LambdaQueryWrapper<StatisticSmsAccountSign> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsAccountSign> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsAccountSign::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsAccountSign::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsAccountSign::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(signName), StatisticSmsAccountSign::getSignName, StrUtil.trim(signName));


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsAccountSign::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsAccountSign::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsAccountSign::getStatisticDate).orderByDesc(StatisticSmsAccountSign::getId);

        return queryWrapper;
    }
}
