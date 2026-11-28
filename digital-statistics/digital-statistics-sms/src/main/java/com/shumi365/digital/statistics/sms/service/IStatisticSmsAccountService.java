package com.shumi365.digital.statistics.sms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.SmsStatisticDateCounterVo;
import com.shumi365.digital.core.common.domain.vo.StatisticDateChartsVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccount;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountQuery;
import com.shumi365.digital.statistics.sms.domain.vo.SubmissionStatisticVO;

import java.util.List;

/**
 * 短信账号统计接口
 *
 * @author qun
 */
public interface IStatisticSmsAccountService extends BaseService<StatisticSmsAccount> {

    /**
     * 分页查询
     *
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticAccount>
     */
    PageVo<StatisticSmsAccount> listByPage(StatisticSmsAccountPageQuery pageQuery);

    /**
     * 根据日期范围查询
     *
     * @param StatisticSmsAccountQuery 查询参数
     * @return SmsStatisticDateCounterVo
     */
    List<SmsStatisticDateCounterVo> sumByStatisticDate(StatisticSmsAccountQuery StatisticSmsAccountQuery);

    /**
     * 查询图表
     *
     * @param StatisticSmsAccountQuery 查询参数
     * @return StatisticDateChartsVo 结果
     */
    StatisticDateChartsVo chartsSmsStatisticAccount(StatisticSmsAccountQuery StatisticSmsAccountQuery);

    /**
     * 查询图表 按月
     *
     * @param StatisticSmsAccountQuery
     * @return
     */
    StatisticDateChartsVo chartsSmsStatisticAccountByMonth(StatisticSmsAccountQuery StatisticSmsAccountQuery);

    /**
     * 按月统计分页查询
     *
     * @param pageQuery
     * @return
     */
    PageVo<StatisticSmsAccountVo> statisticSmsAccountMonthPage(StatisticSmsAccountMonthPageQuery pageQuery);

    /**
     * 按月统计集合
     * @param pageQuery
     * @return
     */
    List<StatisticSmsAccountVo> statisticSmsAccountMonthList(StatisticSmsAccountMonthPageQuery pageQuery);

    /**
     * 统计提交、成功、失败、未知条数
     * @param StatisticSmsAccountQuery
     * @return
     */
    SubmissionStatisticVO accountSubmissionStatistic(StatisticSmsAccountQuery StatisticSmsAccountQuery);

}
