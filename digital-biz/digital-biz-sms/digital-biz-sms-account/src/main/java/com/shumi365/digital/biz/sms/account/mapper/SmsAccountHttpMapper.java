package com.shumi365.digital.biz.sms.account.mapper;

import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountHttp;
import com.shumi365.digital.core.base.BaseMapperPlus;
import org.apache.ibatis.annotations.Select;

/**
 * 账号http数据处理层
 * @author qun
 */
public interface SmsAccountHttpMapper extends BaseMapperPlus<SmsAccountHttp> {

    @Select("select IFNULL(max(account), 400001) from sms_account_http")
    String selectMaxAccount();
}