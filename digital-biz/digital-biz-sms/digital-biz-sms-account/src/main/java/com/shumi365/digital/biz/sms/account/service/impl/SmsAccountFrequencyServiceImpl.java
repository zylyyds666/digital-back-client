package com.shumi365.digital.biz.sms.account.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountFrequency;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountFrequencyMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountFrequencyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 账号频率接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountFrequencyServiceImpl extends BaseServiceImpl<SmsAccountFrequencyMapper, SmsAccountFrequency> implements ISmsAccountFrequencyService {

    @Override
    public List<SmsAccountFrequency> selectListByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return null;
        }

        return list(new LambdaQueryWrapper<SmsAccountFrequency>().eq(SmsAccountFrequency::getAccount, account.trim()).orderByAsc(SmsAccountFrequency::getSecondInterval));
    }

}