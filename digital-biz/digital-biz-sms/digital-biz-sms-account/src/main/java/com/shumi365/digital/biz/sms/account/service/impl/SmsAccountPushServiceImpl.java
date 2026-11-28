package com.shumi365.digital.biz.sms.account.service.impl;

import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountPushUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountPush;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountPushMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountPushService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 账号推送接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountPushServiceImpl extends BaseServiceImpl<SmsAccountPushMapper, SmsAccountPush> implements ISmsAccountPushService {

    @Override
    public SmsAccountPush selectByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return null;
        }

        return getById(account.trim());
    }

    @Override
    public void updateAccountPush(SmsAccountPushUpdateDTO smsAccountPushUpdateDTO) {
        if (null == smsAccountPushUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsAccountPushUpdateDTO.validate();

        SmsAccountPush smsAccountPush = getById(smsAccountPushUpdateDTO.getAccount());

        if (null == smsAccountPush) {
            throw new MyException("账号不存在");
        }

        smsAccountPush.setPushReportStatus(smsAccountPushUpdateDTO.getPushReportStatus());
        smsAccountPush.setPushMoStatus(smsAccountPushUpdateDTO.getPushMoStatus());
        smsAccountPush.setPushSignStatus(smsAccountPushUpdateDTO.getPushSignStatus());
        smsAccountPush.setPushTemplateStatus(smsAccountPushUpdateDTO.getPushTemplateStatus());
        smsAccountPush.setPushReportUrl(smsAccountPushUpdateDTO.getPushReportUrl());
        smsAccountPush.setPushMoUrl(smsAccountPushUpdateDTO.getPushMoUrl());
        smsAccountPush.setPushSignUrl(smsAccountPushUpdateDTO.getPushSignUrl());
        smsAccountPush.setPushTemplateUrl(smsAccountPushUpdateDTO.getPushTemplateUrl());
        updateById(smsAccountPush);
    }
}
