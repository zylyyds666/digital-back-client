package com.shumi365.digital.biz.sms.account.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountLabelAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountLabelDeleteDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountLabel;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountLabelMapper;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountLabelService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 账号标签接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountLabelServiceImpl extends BaseServiceImpl<SmsAccountLabelMapper, SmsAccountLabel> implements ISmsAccountLabelService {

    private final SmsAccountMapper smsAccountMapper;

    @Override
    public List<SmsAccountLabel> selectListByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return null;
        }

        return list(new LambdaQueryWrapper<SmsAccountLabel>().eq(SmsAccountLabel::getAccount, account.trim()).orderByAsc(SmsAccountLabel::getLabel));
    }

    @Override
    public List<String> selectListVoByAccount(String account) {
        List<SmsAccountLabel> list = selectListByAccount(account);

        List<String> listVo = new ArrayList<>();
        if (null != list) {
            for (SmsAccountLabel smsAccountLabel : list) {
                listVo.add(smsAccountLabel.getLabel());
            }
        }

        return listVo;
    }

    @Override
    public void addAccountLabel(SmsAccountLabelAddDTO smsAccountLabelAddDTO) {
        if (null == smsAccountLabelAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsAccountLabelAddDTO.validate();

        String account = smsAccountLabelAddDTO.getAccount();

        SmsAccount smsAccount = smsAccountMapper.selectById(account);
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }
        checkLabelUnique(account, smsAccountLabelAddDTO.getLabel());

        SmsAccountLabel smsAccountLabel = new SmsAccountLabel();
        smsAccountLabel.setAccount(account);
        smsAccountLabel.setCustomerId(smsAccount.getCustomerId());
        smsAccountLabel.setLabel(smsAccountLabelAddDTO.getLabel());

        save(smsAccountLabel);
    }

    @Override
    public void deleteAccountLabel(SmsAccountLabelDeleteDTO deleteDTO) {
        if (null == deleteDTO) {
            throw new MyException("参数不能为空");
        }
        deleteDTO.validate();

        remove(new LambdaQueryWrapper<SmsAccountLabel>().eq(SmsAccountLabel::getAccount, StrUtil.trim(deleteDTO.getAccount())).eq(SmsAccountLabel::getLabel, StrUtil.trim(deleteDTO.getLabel())));
    }

    @Override
    public void checkLabelUnique(String account, String label) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SmsAccountLabel>().eq(StrUtil.isNotBlank(account), SmsAccountLabel::getAccount, StrUtil.trim(account)).eq(SmsAccountLabel::getLabel, StrUtil.trim(label)));
        if (exists) {
            throw new MyException("标签已存在:{}", label);
        }
    }
}