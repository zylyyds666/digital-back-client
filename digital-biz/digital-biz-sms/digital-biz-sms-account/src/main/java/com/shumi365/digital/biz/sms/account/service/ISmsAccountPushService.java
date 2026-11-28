package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountPushUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountPush;


/**
 * 账号推送接口
 * @author qun
 */
public interface ISmsAccountPushService extends BaseService<SmsAccountPush> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return SysAccountPush
     */
    SmsAccountPush selectByAccount(String account);

    /**
     * 修改
     * @param smsAccountPushUpdateDTO 推送参数
     */
    void updateAccountPush(SmsAccountPushUpdateDTO smsAccountPushUpdateDTO);
}