package com.shumi365.digital.biz.sms.account.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountConfigUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountConfig;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountConfigMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountConfigService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 账号配置接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountConfigServiceImpl extends BaseServiceImpl<SmsAccountConfigMapper, SmsAccountConfig> implements ISmsAccountConfigService {

    @Override
    public SmsAccountConfig selectByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return null;
        }

        return getById(account.trim());
    }

    @Override
    public void updateAccountConfig(SmsAccountConfigUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsAccountConfig smsAccountConfig = getById(updateDTO.getAccount());
        if (null == smsAccountConfig) {
            throw new MyException("账号不存在");
        }

        BeanUtil.copyProperties(updateDTO, smsAccountConfig, "account");

        updateById(smsAccountConfig);
    }
}