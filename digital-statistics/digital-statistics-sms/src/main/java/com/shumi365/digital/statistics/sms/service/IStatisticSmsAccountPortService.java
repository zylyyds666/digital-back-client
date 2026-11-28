package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountPortVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountPort;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPortMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPortPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignMonthPageQuery;

/**
 * 短信账号端口统计接口
 * @author qun
 */
public interface IStatisticSmsAccountPortService extends BaseService<StatisticSmsAccountPort> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticAccountPort>
     */
    PageVo<StatisticSmsAccountPort> listByPage(StatisticSmsAccountPortPageQuery pageQuery);

    /**
     * 按月查询
     * @param pageQuery
     * @return
     */
    PageVo<StatisticSmsAccountPortVo> statisticSmsAccountPortMonthPage(StatisticSmsAccountPortMonthPageQuery pageQuery);
}
