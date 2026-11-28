package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailProvince;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsDetailProvincePageQuery;

/**
 * 短信明细省份统计接口
 * @author qun
 */
public interface IStatisticSmsDetailProvinceService extends BaseService<StatisticSmsDetailProvince> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticDetailProvince>
     */
    PageVo<StatisticSmsDetailProvince> listByPage(StatisticSmsDetailProvincePageQuery pageQuery);
}