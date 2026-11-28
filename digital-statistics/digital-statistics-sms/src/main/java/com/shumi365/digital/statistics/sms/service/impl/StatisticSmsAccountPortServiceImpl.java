package com.shumi365.digital.statistics.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountPortVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountPort;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountSign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPortMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPortPageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsAccountPortMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountPortService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信账号端口统计接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsAccountPortServiceImpl extends BaseServiceImpl<StatisticSmsAccountPortMapper, StatisticSmsAccountPort> implements IStatisticSmsAccountPortService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<StatisticSmsAccountPort> listByPage(StatisticSmsAccountPortPageQuery pageQuery) {
        Page<StatisticSmsAccountPort> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public PageVo<StatisticSmsAccountPortVo> statisticSmsAccountPortMonthPage(StatisticSmsAccountPortMonthPageQuery pageQuery) {
        Page<StatisticSmsAccountPort> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        Page<StatisticSmsAccountPortVo> statisticSmsAccountPortVoPage = baseMapper.statisticSmsAccountPortMonthPage(page, pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(statisticSmsAccountPortVoPage.getRecords(), statisticSmsAccountPortVoPage.getTotal());
    }
}
