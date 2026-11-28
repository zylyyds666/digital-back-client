package com.shumi365.digital.statistics.sms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountSign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignPageQuery;

/**
 * 短信账号签名统计接口
 * @author qun
 */
public interface IStatisticSmsAccountSignService extends BaseService<StatisticSmsAccountSign> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticAccountSign>
     */
    PageVo<StatisticSmsAccountSign> listByPage(StatisticSmsAccountSignPageQuery pageQuery);

    /**
     * 按月查询
     * @param pageQuery
     * @return
     */
    PageVo<StatisticSmsAccountSignVo> statisticSmsAccountSignMonthPage(StatisticSmsAccountSignMonthPageQuery pageQuery);
}
