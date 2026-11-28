package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.SmsStatisticDateCounterVo;
import com.shumi365.digital.core.common.domain.vo.StatisticDateChartsVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsGatewayVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGateway;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayQuery;
import com.shumi365.digital.statistics.sms.domain.vo.SubmissionStatisticVO;

import java.util.List;

/**
 * 短信通道统计接口
 * @author qun
 */
public interface IStatisticSmsGatewayService extends BaseService<StatisticSmsGateway> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticGateway>
     */
    PageVo<StatisticSmsGateway> listByPage(StatisticSmsGatewayPageQuery pageQuery);

    /**
     * 根据日期范围查询
     * @param StatisticSmsGatewayQuery 查询参数
     * @return SmsStatisticDateCounterVo
     */
    List<SmsStatisticDateCounterVo> sumByStatisticDate(StatisticSmsGatewayQuery StatisticSmsGatewayQuery);

    /**
     * 查询图表
     * @param StatisticSmsGatewayQuery 查询参数
     * @return
     */
    StatisticDateChartsVo chartsSmsStatisticAccount(StatisticSmsGatewayQuery StatisticSmsGatewayQuery);

    /**
     * 按月统计分页查询
     *
     * @param pageQuery
     * @return
     */
    PageVo<StatisticSmsGatewayVo>  statisticSmsGatewayMonthPage(StatisticSmsGatewayMonthPageQuery pageQuery);

    /**
     * 按月统计查询集合
     *
     * @param pageQuery
     * @return
     */
    List<StatisticSmsGatewayVo>  statisticSmsGatewayMonthList(StatisticSmsGatewayMonthPageQuery pageQuery);

    /**
     * 查询图表 按月
     *
     * @param StatisticSmsGatewayQuery
     * @return
     */
    StatisticDateChartsVo chartsSmsStatisticAccountByMonth(StatisticSmsGatewayQuery StatisticSmsGatewayQuery);

    /**
     * 统计提交、成功、失败、未知条数
     * @param statisticSmsGatewayQuery
     * @return
     */
    SubmissionStatisticVO gatewaySubmissionStatistic(StatisticSmsGatewayQuery statisticSmsGatewayQuery);

}
