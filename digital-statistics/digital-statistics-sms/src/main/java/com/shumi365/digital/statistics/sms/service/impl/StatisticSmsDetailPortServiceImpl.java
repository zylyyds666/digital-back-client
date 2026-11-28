package com.shumi365.digital.statistics.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailPort;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsDetailPortPageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsDetailPortMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsDetailPortService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信明细端口统计接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsDetailPortServiceImpl extends BaseServiceImpl<StatisticSmsDetailPortMapper, StatisticSmsDetailPort> implements IStatisticSmsDetailPortService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<StatisticSmsDetailPort> listByPage(StatisticSmsDetailPortPageQuery pageQuery) {
        Page<StatisticSmsDetailPort> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }
}