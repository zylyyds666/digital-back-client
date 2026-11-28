package com.shumi365.digital.msg.service.impl;

import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.msg.domain.entity.SmsSign;
import com.shumi365.digital.msg.mapper.SmsSignMapper;
import com.shumi365.digital.msg.service.ISmsSignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信签名管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class SmsSignServiceImpl extends BaseServiceImpl<SmsSignMapper, SmsSign> implements ISmsSignService {

    @Autowired
    private RedisTemplateHelper redisTemplate;
}