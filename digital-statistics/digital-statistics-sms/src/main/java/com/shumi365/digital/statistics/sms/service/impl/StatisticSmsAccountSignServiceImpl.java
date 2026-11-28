package com.shumi365.digital.statistics.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccount;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountSign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignPageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsAccountSignMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountSignService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信账号签名统计接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsAccountSignServiceImpl extends BaseServiceImpl<StatisticSmsAccountSignMapper, StatisticSmsAccountSign> implements IStatisticSmsAccountSignService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<StatisticSmsAccountSign> listByPage(StatisticSmsAccountSignPageQuery pageQuery) {
        Page<StatisticSmsAccountSign> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public PageVo<StatisticSmsAccountSignVo> statisticSmsAccountSignMonthPage(StatisticSmsAccountSignMonthPageQuery pageQuery) {
        Page<StatisticSmsAccountSign> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        Page<StatisticSmsAccountSignVo> statisticSmsAccountSignVoPage = baseMapper.statisticSmsAccountSignMonthPage(page, pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(statisticSmsAccountSignVoPage.getRecords(), statisticSmsAccountSignVoPage.getTotal());
    }
}
