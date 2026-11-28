package com.shumi365.digital.statistics.sms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountProvinceVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountProvince;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountSign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountProvinceMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountProvincePageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsAccountProvinceMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountProvinceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 短信账号省份统计接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsAccountProvinceServiceImpl extends BaseServiceImpl<StatisticSmsAccountProvinceMapper, StatisticSmsAccountProvince> implements IStatisticSmsAccountProvinceService {

    @Autowired
    private RedisTemplateHelper redisTemplate;



    @Override
    public PageVo<StatisticSmsAccountProvince> listByPage(StatisticSmsAccountProvincePageQuery pageQuery) {
        Page<StatisticSmsAccountProvince> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public PageVo<StatisticSmsAccountProvinceVo> statisticSmsAccountProvinceMonthPage(StatisticSmsAccountProvinceMonthPageQuery pageQuery) {
        Page<StatisticSmsAccountProvince> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        Page<StatisticSmsAccountProvinceVo> statisticSmsAccountProvinceMonthPage = baseMapper.statisticSmsAccountProvinceMonthPage(page, pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(statisticSmsAccountProvinceMonthPage.getRecords(), statisticSmsAccountProvinceMonthPage.getTotal());
    }


}
