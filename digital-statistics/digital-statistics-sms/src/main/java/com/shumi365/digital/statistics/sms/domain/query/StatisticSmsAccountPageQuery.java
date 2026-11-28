package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccount;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信客户统计分页查询")
@Data
@EqualsAndHashCode(callSuper = true)
public class StatisticSmsAccountPageQuery extends AbstractPageQuery<StatisticSmsAccount> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(getQueryStartDate())) {
            throw new MyException("开始日期不能为空");
        }
        if (ObjUtil.isNull(getQueryEndDate())) {
            throw new MyException("结束日期不能为空");
        }
    }

    @Override
    public LambdaQueryWrapper<StatisticSmsAccount> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsAccount> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsAccount::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(customerId), StatisticSmsAccount::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), StatisticSmsAccount::getAccount, StrUtil.trim(account));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsAccount::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsAccount::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsAccount::getStatisticDate).orderByDesc(StatisticSmsAccount::getId);

        return queryWrapper;
    }
}
