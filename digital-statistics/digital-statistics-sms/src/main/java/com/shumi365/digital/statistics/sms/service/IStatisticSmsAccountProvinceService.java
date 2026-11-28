package com.shumi365.digital.statistics.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountProvinceVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountProvince;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountProvinceMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountProvincePageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignMonthPageQuery;

/**
 * 短信账号省份统计接口
 * @author qun
 */
public interface IStatisticSmsAccountProvinceService extends BaseService<StatisticSmsAccountProvince> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsStatisticAccountProvince>
     */
    PageVo<StatisticSmsAccountProvince> listByPage(StatisticSmsAccountProvincePageQuery pageQuery);


    /**
     * 按月查询
     * @param pageQuery
     * @return
     */
    PageVo<StatisticSmsAccountProvinceVo> statisticSmsAccountProvinceMonthPage(StatisticSmsAccountProvinceMonthPageQuery pageQuery);

}
