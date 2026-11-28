package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetail;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsDetailPageQuery;

/**
 * 短信明细统计接口
 * @author qun
 */
public interface IStatisticSmsDetailService extends BaseService<StatisticSmsDetail> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticDetail>
     */
    PageVo<StatisticSmsDetail> listByPage(StatisticSmsDetailPageQuery pageQuery);
}