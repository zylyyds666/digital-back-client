package com.shumi365.digital.statistics.sms.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountOperatorVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountOperator;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 短信账号运营商统计数据处理层
 * @author qun
 */
public interface StatisticSmsAccountOperatorMapper extends BaseMapperPlus<StatisticSmsAccountOperator> {



    /**
     * 按月查询
     *
     * @param page
     * @param queryWrapper
     * @return
     */
    @Select("select  product_type as productType ," +
            " customer_id as customerId, " +
            " account as account , " +
            " operator as operator , " +
            " date_format(statistic_date, '%Y-%m') as statisticDate, " +
            " IFNULL(sum(submit_counter), 0) as submitCounter, " +
            " IFNULL(sum(success_counter), 0) as successCounter, " +
            " IFNULL(sum(fail_counter), 0) as failCounter  " +
            " from statistic_sms_account_operator ${ew.customSqlSegment}  " +
            " GROUP BY  date_format(statistic_date, '%Y-%m'),customer_id,account,product_type,operator " +
            " order by date_format(statistic_date, '%Y-%m') desc ")
    Page<StatisticSmsAccountOperatorVo> statisticSmsAccountOperatorMonthPage(Page<StatisticSmsAccountOperator> page, @Param(Constants.WRAPPER) Wrapper<StatisticSmsAccountOperator> queryWrapper);
}
