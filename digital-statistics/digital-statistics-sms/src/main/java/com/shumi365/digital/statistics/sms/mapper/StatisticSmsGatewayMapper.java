package com.shumi365.digital.statistics.sms.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.SmsStatisticDateCounterVo;
import com.shumi365.digital.core.common.domain.vo.SmsStatisticDateMonthCounterVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsGatewayVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccount;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGateway;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayQuery;
import com.shumi365.digital.statistics.sms.domain.vo.SubmissionStatisticVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 短信通道统计数据处理层
 *
 * @author qun
 */
public interface StatisticSmsGatewayMapper extends BaseMapperPlus<StatisticSmsGateway> {

    List<SmsStatisticDateCounterVo> sumByStatisticDate(StatisticSmsGatewayQuery statisticSmsGatewayQuery);

    List<SmsStatisticDateMonthCounterVo> statisticsByMonth(StatisticSmsGatewayQuery statisticSmsGatewayQuery);

    /**
     * 按月查询
     *
     * @param page
     * @param queryWrapper
     * @return
     */
    @Select("select  product_type as productType ," +
            " supplier_id as supplierId, " +
            " gateway as gateway , " +
            " date_format(statistic_date, '%Y-%m') as statisticDate, " +
            " IFNULL(sum(send_counter), 0) as sendCounter, " +
            " IFNULL(sum(success_counter), 0) as successCounter, " +
            " IFNULL(sum(fail_counter), 0) as failCounter  " +
            " from statistic_sms_gateway ${ew.customSqlSegment}  " +
            " GROUP BY  date_format(statistic_date, '%Y-%m'),supplier_id,gateway,product_type " +
            " order by date_format(statistic_date, '%Y-%m') desc ")
    Page<StatisticSmsGatewayVo> statisticSmsGatewayMonthPage(Page<StatisticSmsGateway> page, @Param(Constants.WRAPPER) Wrapper<StatisticSmsGateway> queryWrapper);

    /**
     * 按月查询集合
     *
     * @param queryWrapper
     * @return
     */
    @Select("select  product_type as productType ," +
            " supplier_id as supplierId, " +
            " gateway as gateway , " +
            " date_format(statistic_date, '%Y-%m') as statisticDate, " +
            " IFNULL(sum(send_counter), 0) as sendCounter, " +
            " IFNULL(sum(success_counter), 0) as successCounter, " +
            " IFNULL(sum(fail_counter), 0) as failCounter  " +
            " from statistic_sms_gateway ${ew.customSqlSegment}  " +
            " GROUP BY  date_format(statistic_date, '%Y-%m'),supplier_id,gateway,product_type " +
            " order by date_format(statistic_date, '%Y-%m') desc ")
    List<StatisticSmsGatewayVo> statisticSmsGatewayMonthList(@Param(Constants.WRAPPER) Wrapper<StatisticSmsGateway> queryWrapper);


    /**
     * 统计提交、成功、失败、未知条数
     *
     * @param queryWrapper
     * @return
     */
    @Select(
            " select   IFNULL(sum(send_counter), 0) as submitCounter, " +
                    " IFNULL(sum(success_counter), 0) as successCounter, " +
                    " IFNULL(sum(fail_counter), 0) as failCounter , " +
                    " IFNULL((IFNULL(sum(send_counter), 0) - IFNULL(sum(success_counter), 0) - IFNULL(sum(fail_counter), 0)), 0) as unknownCounter " +
                    " from statistic_sms_gateway ${ew.customSqlSegment}  "
    )
    SubmissionStatisticVO gatewaySubmissionStatistic(@Param(Constants.WRAPPER) Wrapper<StatisticSmsGateway> queryWrapper);
}
