package com.shumi365.digital.statistics.sms.service.impl;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.*;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccount;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountQuery;
import com.shumi365.digital.statistics.sms.domain.vo.SubmissionStatisticVO;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsAccountMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 短信账号统计接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsAccountServiceImpl extends BaseServiceImpl<StatisticSmsAccountMapper, StatisticSmsAccount> implements IStatisticSmsAccountService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<StatisticSmsAccount> listByPage(StatisticSmsAccountPageQuery pageQuery) {
        Page<StatisticSmsAccount> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public List<SmsStatisticDateCounterVo> sumByStatisticDate(StatisticSmsAccountQuery StatisticSmsAccountQuery) {
        return baseMapper.sumByStatisticDate(StatisticSmsAccountQuery);
    }

    @Override
    public StatisticDateChartsVo chartsSmsStatisticAccount(StatisticSmsAccountQuery StatisticSmsAccountQuery) {
        // 检验参数
        StatisticSmsAccountQuery.validate();

        List<SmsStatisticDateCounterVo> list = baseMapper.sumByStatisticDate(StatisticSmsAccountQuery);

        // 将list转为map
        Map<String, SmsStatisticDateCounterVo> map = new HashMap<>();
        if (null != list && !list.isEmpty()) {
            for (SmsStatisticDateCounterVo smsStatisticDateCounterVo : list) {
                String mapKey = DateUtil.formatDate(smsStatisticDateCounterVo.getStatisticDate());
                SmsStatisticDateCounterVo mapValue = map.get(mapKey);
                if (null != mapValue) {
                    mapValue.setTotalCounter(mapValue.getTotalCounter() + smsStatisticDateCounterVo.getTotalCounter());
                    mapValue.setSuccessCounter(mapValue.getSuccessCounter() + smsStatisticDateCounterVo.getSuccessCounter());
                    mapValue.setFailCounter(mapValue.getFailCounter() + smsStatisticDateCounterVo.getFailCounter());
                } else {
                    map.put(mapKey, smsStatisticDateCounterVo);
                }
            }
        }

        List<String> dateList = new ArrayList<>();
        List<String> totalList = new ArrayList<>();
        List<String> successList = new ArrayList<>();
        List<String> failList = new ArrayList<>();
        List<String> unknownList = new ArrayList<>();

        List<DateTime> rangeToList = DateUtil.rangeToList(StatisticSmsAccountQuery.getQueryStartDate(), StatisticSmsAccountQuery.getQueryEndDate(), DateField.DAY_OF_YEAR);
        for (DateTime dateTime : rangeToList) {
            String dateStr = dateTime.toDateStr();
            SmsStatisticDateCounterVo smsStatisticDateCounterVo = map.get(dateStr);

            dateList.add(dateStr);
            if (null != smsStatisticDateCounterVo) {
                totalList.add(String.valueOf(smsStatisticDateCounterVo.getTotalCounter()));
                successList.add(String.valueOf(smsStatisticDateCounterVo.getSuccessCounter()));
                failList.add(String.valueOf(smsStatisticDateCounterVo.getFailCounter()));
                unknownList.add(String.valueOf(smsStatisticDateCounterVo.getTotalCounter() - smsStatisticDateCounterVo.getSuccessCounter() - smsStatisticDateCounterVo.getFailCounter()));
            } else {
                totalList.add("0");
                successList.add("0");
                failList.add("0");
                unknownList.add("0");
            }
        }

        StatisticDateChartsVo statisticDateChartsVo = new StatisticDateChartsVo();
        statisticDateChartsVo.setDateList(dateList);
        statisticDateChartsVo.setTotalList(totalList);
        statisticDateChartsVo.setSuccessList(successList);
        statisticDateChartsVo.setFailList(failList);
        statisticDateChartsVo.setUnknownList(unknownList);

        return statisticDateChartsVo;
    }

    @Override
    public StatisticDateChartsVo chartsSmsStatisticAccountByMonth(StatisticSmsAccountQuery StatisticSmsAccountQuery) {
        // 检验参数
        StatisticSmsAccountQuery.validate();

        List<SmsStatisticDateMonthCounterVo> list = baseMapper.statisticsByMonth(StatisticSmsAccountQuery);

        // 将list转为map
        Map<String, SmsStatisticDateMonthCounterVo> map = new HashMap<>();
        if (null != list && !list.isEmpty()) {
            for (SmsStatisticDateMonthCounterVo smsStatisticDateMonthCounterVo : list) {
                String mapKey = smsStatisticDateMonthCounterVo.getStatisticDate();
                SmsStatisticDateMonthCounterVo mapValue = map.get(mapKey);
                if (null != mapValue) {
                    mapValue.setTotalCounter(mapValue.getTotalCounter() + smsStatisticDateMonthCounterVo.getTotalCounter());
                    mapValue.setSuccessCounter(mapValue.getSuccessCounter() + smsStatisticDateMonthCounterVo.getSuccessCounter());
                    mapValue.setFailCounter(mapValue.getFailCounter() + smsStatisticDateMonthCounterVo.getFailCounter());
                } else {
                    map.put(mapKey, smsStatisticDateMonthCounterVo);
                }
            }
        }

        List<String> dateList = new ArrayList<>();
        List<String> totalList = new ArrayList<>();
        List<String> successList = new ArrayList<>();
        List<String> failList = new ArrayList<>();
        List<String> unknownList = new ArrayList<>();

        List<String> rangeToList = DateUtil.rangeToList(
                        StatisticSmsAccountQuery.getQueryStartDate(),
                        StatisticSmsAccountQuery.getQueryEndDate(),
                        DateField.MONTH
                ).stream()
// 核心：格式化为YYYY-MM，直接得到2026-01、2026-02这类结果
                .map(date -> DateUtil.format(date, "yyyy-MM"))
// 去重（避免极端情况重复）
                .distinct()
                .collect(Collectors.toList());
        for (String dateTime : rangeToList) {

            SmsStatisticDateMonthCounterVo smsStatisticDateMonthCounterVo = map.get(dateTime);

            dateList.add(dateTime);
            if (null != smsStatisticDateMonthCounterVo) {
                totalList.add(String.valueOf(smsStatisticDateMonthCounterVo.getTotalCounter()));
                successList.add(String.valueOf(smsStatisticDateMonthCounterVo.getSuccessCounter()));
                failList.add(String.valueOf(smsStatisticDateMonthCounterVo.getFailCounter()));
                unknownList.add(String.valueOf(smsStatisticDateMonthCounterVo.getTotalCounter() - smsStatisticDateMonthCounterVo.getSuccessCounter() - smsStatisticDateMonthCounterVo.getFailCounter()));
            } else {
                totalList.add("0");
                successList.add("0");
                failList.add("0");
                unknownList.add("0");
            }
        }

        StatisticDateChartsVo statisticDateChartsVo = new StatisticDateChartsVo();
        statisticDateChartsVo.setDateList(dateList);
        statisticDateChartsVo.setTotalList(totalList);
        statisticDateChartsVo.setSuccessList(successList);
        statisticDateChartsVo.setFailList(failList);
        statisticDateChartsVo.setUnknownList(unknownList);

        return statisticDateChartsVo;
    }

    @Override
    public PageVo<StatisticSmsAccountVo> statisticSmsAccountMonthPage(StatisticSmsAccountMonthPageQuery pageQuery) {
        Page<StatisticSmsAccount> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        Page<StatisticSmsAccountVo> statisticSmsAccountVoPage = baseMapper.statisticSmsAccountMonthPage(page, pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(statisticSmsAccountVoPage.getRecords(), statisticSmsAccountVoPage.getTotal());
    }

    @Override
    public List<StatisticSmsAccountVo> statisticSmsAccountMonthList(StatisticSmsAccountMonthPageQuery pageQuery) {
        return baseMapper.statisticSmsAccountMonthList(pageQuery.toLambdaQueryWrapper());
    }

    @Override
    public SubmissionStatisticVO accountSubmissionStatistic(StatisticSmsAccountQuery statisticSmsAccountQuery) {
        return baseMapper.accountSubmissionStatistic(statisticSmsAccountQuery.toLambdaQueryWrapper());
    }
}
