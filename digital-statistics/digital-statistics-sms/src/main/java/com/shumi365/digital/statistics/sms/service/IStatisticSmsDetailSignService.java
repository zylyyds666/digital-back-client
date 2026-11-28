package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailSign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsDetailSignPageQuery;

/**
 * 短信明细签名统计接口
 * @author qun
 */
public interface IStatisticSmsDetailSignService extends BaseService<StatisticSmsDetailSign> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticDetailSign>
     */
    PageVo<StatisticSmsDetailSign> listByPage(StatisticSmsDetailSignPageQuery pageQuery);
}