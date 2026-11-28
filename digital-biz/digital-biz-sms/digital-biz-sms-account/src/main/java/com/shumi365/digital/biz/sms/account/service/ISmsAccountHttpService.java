package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountHttp;

/**
 * 账号http接口
 * @author qun
 */
public interface ISmsAccountHttpService extends BaseService<SmsAccountHttp> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return SmsAccountCmpp
     */
    SmsAccountHttp selectByAccount(String account);

    /**
     * 查询最小未使用的账号
     * @return 账号
     */
    String queryMinUnusedAccount();

    /**
     * 重置密码
     * @param account 账号
     */
    void resetAccountPassword(String account);
}