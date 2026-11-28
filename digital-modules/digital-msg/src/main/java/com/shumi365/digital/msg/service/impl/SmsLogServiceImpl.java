package com.shumi365.digital.msg.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.msg.domain.entity.SmsLog;
import com.shumi365.digital.msg.domain.query.SmsLogPageQuery;
import com.shumi365.digital.msg.domain.vo.SmsLogVo;
import com.shumi365.digital.msg.mapper.SmsLogMapper;
import com.shumi365.digital.msg.service.ISmsLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 短信日志管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class SmsLogServiceImpl extends BaseServiceImpl<SmsLogMapper, SmsLog> implements ISmsLogService {

    @Autowired
    private RedisTemplateHelper redisTemplate;


    @Override
    public PageVo<SmsLogVo> listByPage(SmsLogPageQuery pageQuery) {
        Page<SmsLog> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        convertDict(page.getRecords());

        return PageVoUtil.create(BeanUtil.copyToList(page.getRecords(), SmsLogVo.class), page.getTotal());
    }

    @Override
    public SmsLogVo selectSmsLogById(Long id) {
        SmsLog smsLog = getById(id);
        convertDict(smsLog);

        return BeanUtil.copyProperties(smsLog, SmsLogVo.class);
    }

    public void convertDict(List<SmsLog> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((SmsLog smsLog) -> {
                convertDict(smsLog);
            });
        }
    }

    public void convertDict(SmsLog smsLog) {
        if (null == smsLog) {
            return ;
        }
    }
}