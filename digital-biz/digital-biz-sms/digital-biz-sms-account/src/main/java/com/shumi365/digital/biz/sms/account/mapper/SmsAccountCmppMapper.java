package com.shumi365.digital.biz.sms.account.mapper;

import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountCmpp;
import com.shumi365.digital.core.base.BaseMapperPlus;
import org.apache.ibatis.annotations.Select;

/**
 * 账号cmpp数据处理层
 * @author qun
 */
public interface SmsAccountCmppMapper extends BaseMapperPlus<SmsAccountCmpp> {

    @Select("select IFNULL(max(account), 700001) from sms_account_cmpp")
    String selectMaxAccount();
}