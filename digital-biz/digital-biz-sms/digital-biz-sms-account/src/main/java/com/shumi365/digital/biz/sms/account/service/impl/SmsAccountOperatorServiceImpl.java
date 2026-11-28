package com.shumi365.digital.biz.sms.account.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountOperatorUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountOperator;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountOperatorMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountOperatorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 账号运营商接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountOperatorServiceImpl extends BaseServiceImpl<SmsAccountOperatorMapper, SmsAccountOperator> implements ISmsAccountOperatorService {

    @Override
    public SmsAccountOperator selectByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return null;
        }

        return getById(account.trim());
    }

    @Override
    public void updateAccountOperator(SmsAccountOperatorUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsAccountOperator smsAccountOperator = getById(updateDTO.getAccount());
        if (null == smsAccountOperator) {
            throw new MyException("账号不存在");
        }

        BeanUtil.copyProperties(updateDTO, smsAccountOperator, "account");

        updateById(smsAccountOperator);
    }
}