package com.shumi365.digital.statistics.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayOperator;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayOperatorPageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsGatewayOperatorMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsGatewayOperatorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信通道运营商统计接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsGatewayOperatorServiceImpl extends BaseServiceImpl<StatisticSmsGatewayOperatorMapper, StatisticSmsGatewayOperator> implements IStatisticSmsGatewayOperatorService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<StatisticSmsGatewayOperator> listByPage(StatisticSmsGatewayOperatorPageQuery pageQuery) {
        Page<StatisticSmsGatewayOperator> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }
}