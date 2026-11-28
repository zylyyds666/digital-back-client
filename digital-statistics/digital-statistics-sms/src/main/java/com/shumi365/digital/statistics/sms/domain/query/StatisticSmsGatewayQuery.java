package com.shumi365.digital.statistics.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractQuery;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGateway;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Schema(description = "短信通道统计分页查询")
@Data
public class StatisticSmsGatewayQuery extends AbstractQuery<StatisticSmsGateway> {

    @Schema(description = "短信产品类型")
    @Hidden
    private String productType;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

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
    public LambdaQueryWrapper<StatisticSmsGateway> addLambdaQueryCondition() {
        LambdaQueryWrapper<StatisticSmsGateway> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(productType), StatisticSmsGateway::getProductType, productType);

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), StatisticSmsGateway::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), StatisticSmsGateway::getGateway, StrUtil.trim(gateway));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), StatisticSmsGateway::getStatisticDate, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), StatisticSmsGateway::getStatisticDate, getQueryEndDate());

        queryWrapper.orderByDesc(StatisticSmsGateway::getStatisticDate).orderByDesc(StatisticSmsGateway::getId);

        return queryWrapper;
    }
}
