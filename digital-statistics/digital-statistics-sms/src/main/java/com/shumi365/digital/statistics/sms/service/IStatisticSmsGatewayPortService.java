package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayPort;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayPortPageQuery;

/**
 * 短信通道端口统计接口
 * @author qun
 */
public interface IStatisticSmsGatewayPortService extends BaseService<StatisticSmsGatewayPort> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticGatewayPort>
     */
    PageVo<StatisticSmsGatewayPort> listByPage(StatisticSmsGatewayPortPageQuery pageQuery);
}