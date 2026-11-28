package com.shumi365.digital.statistics.sms.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountSign;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 短信账号签名统计数据处理层
 * @author qun
 */
public interface StatisticSmsAccountSignMapper extends BaseMapperPlus<StatisticSmsAccountSign> {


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
            " sign_name as signName , " +
            " date_format(statistic_date, '%Y-%m') as statisticDate, " +
            " IFNULL(sum(submit_counter), 0) as submitCounter, " +
            " IFNULL(sum(success_counter), 0) as successCounter, " +
            " IFNULL(sum(fail_counter), 0) as failCounter  " +
            " from statistic_sms_account_sign ${ew.customSqlSegment}  " +
            " GROUP BY  date_format(statistic_date, '%Y-%m'),customer_id,account,product_type,sign_name " +
            " order by date_format(statistic_date, '%Y-%m') desc ")
    Page<StatisticSmsAccountSignVo> statisticSmsAccountSignMonthPage(Page<StatisticSmsAccountSign> page, @Param(Constants.WRAPPER) Wrapper<StatisticSmsAccountSign> queryWrapper);

}
