package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountOperatorVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountPortVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountOperator;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountOperatorMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountOperatorPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPortMonthPageQuery;

/**
 * 短信账号运营商统计接口
 * @author qun
 */
public interface IStatisticSmsAccountOperatorService extends BaseService<StatisticSmsAccountOperator> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<StatisticSmsAccountOperator>
     */
    PageVo<StatisticSmsAccountOperator> listByPage(StatisticSmsAccountOperatorPageQuery pageQuery);

    /**
     * 按月查询
     * @param pageQuery
     * @return
     */
    PageVo<StatisticSmsAccountOperatorVo> statisticSmsAccountOperatorMonthPage(StatisticSmsAccountOperatorMonthPageQuery pageQuery);
}
