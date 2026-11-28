package com.shumi365.digital.statistics.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountOperatorVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountPortVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountOperator;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountPort;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountOperatorMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountOperatorPageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsAccountOperatorMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountOperatorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信账号运营商统计接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsAccountOperatorServiceImpl extends BaseServiceImpl<StatisticSmsAccountOperatorMapper, StatisticSmsAccountOperator> implements IStatisticSmsAccountOperatorService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<StatisticSmsAccountOperator> listByPage(StatisticSmsAccountOperatorPageQuery pageQuery) {
        Page<StatisticSmsAccountOperator> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public PageVo<StatisticSmsAccountOperatorVo> statisticSmsAccountOperatorMonthPage(StatisticSmsAccountOperatorMonthPageQuery pageQuery) {
        Page<StatisticSmsAccountOperator> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        Page<StatisticSmsAccountOperatorVo> statisticSmsAccountOperatorVoPage = baseMapper.statisticSmsAccountOperatorMonthPage(page, pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(statisticSmsAccountOperatorVoPage.getRecords(), statisticSmsAccountOperatorVoPage.getTotal());
    }
}
