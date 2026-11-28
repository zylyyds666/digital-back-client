package com.shumi365.digital.biz.sms.account.service.impl;

import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PasswordUtil;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCmppUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountCmpp;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountCmppMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountCmppService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 账号cmpp接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountCmppServiceImpl extends BaseServiceImpl<SmsAccountCmppMapper, SmsAccountCmpp> implements ISmsAccountCmppService {

    @Override
    public SmsAccountCmpp selectByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return null;
        }

        return getById(account.trim());
    }

    @Override
    public String queryMinUnusedAccount() {
        String account = baseMapper.selectMaxAccount();
        if (StringUtils.isBlank(account)) {
            account = "700001";
        } else {
            try {
                account = String.valueOf(Integer.parseInt(account) + 1);
            } catch (Exception e) {
                throw new MyException("生成cmpp账号异常");
            }
        }

        return account;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateAccountCmpp(SmsAccountCmppUpdateDTO smsAccountCmppUpdateDTO) {
        if (null == smsAccountCmppUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsAccountCmppUpdateDTO.validate();

        String account = smsAccountCmppUpdateDTO.getAccount();

        SmsAccountCmpp smsAccountCmpp = getById(account);
        if (null == smsAccountCmpp) {
            throw new MyException("账号不存在");
        }

        // 修改参数
        smsAccountCmpp.setSrcId(smsAccountCmppUpdateDTO.getSrcId());
        smsAccountCmpp.setSocketCount(smsAccountCmppUpdateDTO.getSocketCount());
        smsAccountCmpp.setSpeed(smsAccountCmppUpdateDTO.getSpeed());

        updateById(smsAccountCmpp);
    }

    @Override
    public void resetAccountPassword(String account) {
        if (StringUtils.isBlank(account)) {
            throw new MyException("接口账号不能为空");
        }

        lambdaUpdate().set(SmsAccountCmpp::getSharedSecret, PasswordUtil.randomPasswordApi())
                .eq(SmsAccountCmpp::getAccount, account)
                .update();
    }
}