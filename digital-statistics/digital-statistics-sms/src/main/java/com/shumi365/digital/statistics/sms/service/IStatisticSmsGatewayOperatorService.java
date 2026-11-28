package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayOperator;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayOperatorPageQuery;

/**
 * 短信通道运营商统计接口
 * @author qun
 */
public interface IStatisticSmsGatewayOperatorService extends BaseService<StatisticSmsGatewayOperator> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticGatewayOperator>
     */
    PageVo<StatisticSmsGatewayOperator> listByPage(StatisticSmsGatewayOperatorPageQuery pageQuery);
}