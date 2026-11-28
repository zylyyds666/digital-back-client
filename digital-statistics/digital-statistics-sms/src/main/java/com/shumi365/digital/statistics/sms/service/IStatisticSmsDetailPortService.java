package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailPort;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsDetailPortPageQuery;

/**
 * 短信明细端口统计接口
 * @author qun
 */
public interface IStatisticSmsDetailPortService extends BaseService<StatisticSmsDetailPort> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticDetailPort>
     */
    PageVo<StatisticSmsDetailPort> listByPage(StatisticSmsDetailPortPageQuery pageQuery);
}