package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCmppUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountCmpp;


/**
 * 账号cmpp接口
 * @author qun
 */
public interface ISmsAccountCmppService extends BaseService<SmsAccountCmpp> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return SmsAccountCmpp
     */
    SmsAccountCmpp selectByAccount(String account);

    /**
     * 查询最小未使用的账号
     * @return 账号
     */
    String queryMinUnusedAccount();

    /**
     * 修改
     * @param smsAccountCmppUpdateDTO 参数
     */
    void updateAccountCmpp(SmsAccountCmppUpdateDTO smsAccountCmppUpdateDTO);

    /**
     * 重置密码
     * @param account 账号
     */
    void resetAccountPassword(String account);
}