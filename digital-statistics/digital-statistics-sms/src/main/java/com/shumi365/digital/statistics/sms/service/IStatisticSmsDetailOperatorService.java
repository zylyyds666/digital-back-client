package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailOperator;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsDetailOperatorPageQuery;

/**
 * 短信明细运营商统计接口
 * @author qun
 */
public interface IStatisticSmsDetailOperatorService extends BaseService<StatisticSmsDetailOperator> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticDetailOperator>
     */
    PageVo<StatisticSmsDetailOperator> listByPage(StatisticSmsDetailOperatorPageQuery pageQuery);
}