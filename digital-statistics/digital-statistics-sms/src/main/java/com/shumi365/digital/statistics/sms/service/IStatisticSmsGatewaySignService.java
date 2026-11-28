package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewaySign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewaySignPageQuery;

/**
 * 短信通道签名统计接口
 * @author qun
 */
public interface IStatisticSmsGatewaySignService extends BaseService<StatisticSmsGatewaySign> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticGatewaySign>
     */
    PageVo<StatisticSmsGatewaySign> listByPage(StatisticSmsGatewaySignPageQuery pageQuery);
}