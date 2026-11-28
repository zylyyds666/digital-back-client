package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountConfigUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountConfig;


/**
 * 账号配置接口
 * @author qun
 */
public interface ISmsAccountConfigService extends BaseService<SmsAccountConfig> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return SysAccountConfig
     */
    SmsAccountConfig selectByAccount(String account);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateAccountConfig(SmsAccountConfigUpdateDTO updateDTO);
}