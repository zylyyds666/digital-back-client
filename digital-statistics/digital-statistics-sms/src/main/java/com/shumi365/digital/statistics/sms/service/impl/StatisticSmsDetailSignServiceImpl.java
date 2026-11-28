package com.shumi365.digital.statistics.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsDetailSign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsDetailSignPageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsDetailSignMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsDetailSignService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信明细签名统计接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsDetailSignServiceImpl extends BaseServiceImpl<StatisticSmsDetailSignMapper, StatisticSmsDetailSign> implements IStatisticSmsDetailSignService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<StatisticSmsDetailSign> listByPage(StatisticSmsDetailSignPageQuery pageQuery) {
        Page<StatisticSmsDetailSign> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }
}