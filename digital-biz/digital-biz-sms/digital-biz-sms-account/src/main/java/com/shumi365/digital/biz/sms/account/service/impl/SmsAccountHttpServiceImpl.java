package com.shumi365.digital.biz.sms.account.service.impl;

import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PasswordUtil;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountHttp;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountHttpMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountHttpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 账号http接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountHttpServiceImpl extends BaseServiceImpl<SmsAccountHttpMapper, SmsAccountHttp> implements ISmsAccountHttpService {

    @Override
    public SmsAccountHttp selectByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return null;
        }

        return getById(account.trim());
    }

    @Override
    public String queryMinUnusedAccount() {
        String account = baseMapper.selectMaxAccount();
        if (StringUtils.isBlank(account)) {
            account = "400001";
        } else {
            try {
                account = String.valueOf(Integer.parseInt(account) + 1);
            } catch (Exception e) {
                throw new MyException("生成http账号异常");
            }
        }

        return account;
    }

    @Override
    public void resetAccountPassword(String account) {
        if (StringUtils.isBlank(account)) {
            throw new MyException("接口账号不能为空");
        }

        lambdaUpdate().set(SmsAccountHttp::getPassword, PasswordUtil.randomPasswordApi())
                .eq(SmsAccountHttp::getAccount, account)
                .update();
    }
}