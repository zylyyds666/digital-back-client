package com.shumi365.digital.statistics.sms.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.core.common.domain.vo.SmsStatisticDateCounterVo;
import com.shumi365.digital.core.common.domain.vo.SmsStatisticDateMonthCounterVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccount;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountQuery;
import com.shumi365.digital.statistics.sms.domain.vo.SubmissionStatisticVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 短信账号统计数据处理层
 *
 * @author qun
 */
public interface StatisticSmsAccountMapper extends BaseMapperPlus<StatisticSmsAccount> {

    List<SmsStatisticDateCounterVo> sumByStatisticDate(StatisticSmsAccountQuery statisticSmsAccountQuery);


    List<SmsStatisticDateMonthCounterVo> statisticsByMonth(StatisticSmsAccountQuery statisticSmsAccountQuery);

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
            " date_format(statistic_date, '%Y-%m') as statisticDate, " +
            " IFNULL(sum(submit_counter), 0) as submitCounter, " +
            " IFNULL(sum(success_counter), 0) as successCounter, " +
            " IFNULL(sum(fail_counter), 0) as failCounter  " +
            " from statistic_sms_account ${ew.customSqlSegment}  " +
            " GROUP BY  date_format(statistic_date, '%Y-%m'),customer_id,account,product_type " +
            " order by date_format(statistic_date, '%Y-%m') desc ")
    Page<StatisticSmsAccountVo> statisticSmsAccountMonthPage(Page<StatisticSmsAccount> page, @Param(Constants.WRAPPER) Wrapper<StatisticSmsAccount> queryWrapper);

    /**
     * 按月查询
     *
     * @param queryWrapper
     * @return
     */
    @Select("select  product_type as productType ," +
            " customer_id as customerId, " +
            " account as account , " +
            " date_format(statistic_date, '%Y-%m') as statisticDate, " +
            " IFNULL(sum(submit_counter), 0) as submitCounter, " +
            " IFNULL(sum(success_counter), 0) as successCounter, " +
            " IFNULL(sum(fail_counter), 0) as failCounter  " +
            " from statistic_sms_account ${ew.customSqlSegment}  " +
            " GROUP BY  date_format(statistic_date, '%Y-%m'),customer_id,account,product_type " +
            " order by date_format(statistic_date, '%Y-%m') desc ")
    List<StatisticSmsAccountVo> statisticSmsAccountMonthList(@Param(Constants.WRAPPER) Wrapper<StatisticSmsAccount> queryWrapper);


    /**
     * 统计提交、成功、失败、未知条数
     *
     * @param queryWrapper
     * @return
     */
    @Select(
            " select   IFNULL(sum(submit_counter), 0) as submitCounter, " +
                    " IFNULL(sum(success_counter), 0) as successCounter, " +
                    " IFNULL(sum(fail_counter), 0) as failCounter  ," +
                    " IFNULL((IFNULL(sum(submit_counter), 0) - IFNULL(sum(success_counter), 0) - IFNULL(sum(fail_counter), 0)), 0) as unknownCounter " +
                    " from statistic_sms_account ${ew.customSqlSegment}  "
    )
    SubmissionStatisticVO accountSubmissionStatistic(@Param(Constants.WRAPPER) Wrapper<StatisticSmsAccount> queryWrapper);


}
