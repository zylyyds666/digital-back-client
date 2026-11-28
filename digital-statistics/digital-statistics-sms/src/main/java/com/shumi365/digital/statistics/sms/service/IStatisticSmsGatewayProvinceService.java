package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayProvince;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayProvincePageQuery;

/**
 * 短信通道省份统计接口
 * @author qun
 */
public interface IStatisticSmsGatewayProvinceService extends BaseService<StatisticSmsGatewayProvince> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticGatewayProvince>
     */
    PageVo<StatisticSmsGatewayProvince> listByPage(StatisticSmsGatewayProvincePageQuery pageQuery);
}