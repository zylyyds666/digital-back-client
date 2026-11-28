package com.shumi365.digital.msg.service.impl;

import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.msg.domain.entity.SmsTemplate;
import com.shumi365.digital.msg.mapper.SmsTemplateMapper;
import com.shumi365.digital.msg.service.ISmsTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信模板管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class SmsTemplateServiceImpl extends BaseServiceImpl<SmsTemplateMapper, SmsTemplate> implements ISmsTemplateService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public SmsTemplate selectByTemplateCode(String templateCode) {
        return null;
    }
}