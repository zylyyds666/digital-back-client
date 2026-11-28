package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountOperatorUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountOperator;


/**
 * 账号运营商接口
 * @author qun
 */
public interface ISmsAccountOperatorService extends BaseService<SmsAccountOperator> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return SysAccountOperator
     */
    SmsAccountOperator selectByAccount(String account);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateAccountOperator(SmsAccountOperatorUpdateDTO updateDTO);
}