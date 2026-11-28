package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountFrequency;

import java.util.List;

/**
 * 账号频率接口
 * @author qun
 */
public interface ISmsAccountFrequencyService extends BaseService<SmsAccountFrequency> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return List<SysAccountFrequency>
     */
    List<SmsAccountFrequency> selectListByAccount(String account);
}