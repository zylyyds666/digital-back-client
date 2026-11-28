package com.shumi365.digital.msg.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.msg.domain.entity.SmsPlatform;
import com.shumi365.digital.msg.mapper.SmsPlatformMapper;
import com.shumi365.digital.msg.service.ISmsPlatformService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信平台管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class SmsPlatformServiceImpl extends BaseServiceImpl<SmsPlatformMapper, SmsPlatform> implements ISmsPlatformService {

    @Override
    public SmsPlatform selectByPlatformTypeAndSmsKey(String platformType, String smsKey) {
        LambdaQueryWrapper<SmsPlatform> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SmsPlatform::getPlatformType, platformType)
                .eq(SmsPlatform::getSmsKey, smsKey)
                .orderByDesc(SmsPlatform::getCreateTime);

        return baseMapper.selectOne(queryWrapper);
    }
}