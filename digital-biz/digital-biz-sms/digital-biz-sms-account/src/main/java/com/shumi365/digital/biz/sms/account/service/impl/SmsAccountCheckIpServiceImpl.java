package com.shumi365.digital.biz.sms.account.service.impl;

import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpAddBatchDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountCheckIp;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountCheckIpMapper;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountCheckIpService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.IpUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 客户账号绑定ip接口实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountCheckIpServiceImpl extends BaseServiceImpl<SmsAccountCheckIpMapper, SmsAccountCheckIp> implements ISmsAccountCheckIpService {

    private final SmsAccountMapper smsAccountMapper;

    @Override
    public List<SmsAccountCheckIp> selectListByAccount(String account) {
        return baseMapper.selectList(new LambdaQueryWrapper<SmsAccountCheckIp>()
                .eq(SmsAccountCheckIp::getAccount, account)
                .orderByDesc(SmsAccountCheckIp::getCreateTime));
    }

    @Override
    public void addSmsAccountCheckIp(SmsAccountCheckIpAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }

        addDTO.validate();

        SmsAccount smsAccount = smsAccountMapper.selectById(addDTO.getAccount());
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }

        SmsAccountCheckIp smsAccountCheckIp = new SmsAccountCheckIp();
        smsAccountCheckIp.setCustomerId(smsAccount.getCustomerId());
        smsAccountCheckIp.setAccount(addDTO.getAccount());
        smsAccountCheckIp.setIp(addDTO.getIp());

        baseMapper.insert(smsAccountCheckIp);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addBatchSmsAccountCheckIp(SmsAccountCheckIpAddBatchDTO addBatchDTO) {
        if (null == addBatchDTO) {
            throw new MyException("参数不能为空");
        }

        addBatchDTO.validate();

        String account = addBatchDTO.getAccount();

        SmsAccount smsAccount = smsAccountMapper.selectById(addBatchDTO.getAccount());
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }

        Long customerId = smsAccount.getCustomerId();

        List<String> ips = addBatchDTO.getIps();
        if (!ArrayUtil.isEmpty(ips)) {
            for (String ip : ips) {
                if (!IpUtil.isValidIpv4(ip)) {
                    throw new MyException("ip格式错误：" + ip);
                }

                SmsAccountCheckIp smsAccountCheckIp = new SmsAccountCheckIp();
                smsAccountCheckIp.setCustomerId(customerId);
                smsAccountCheckIp.setAccount(account);
                smsAccountCheckIp.setIp(ip);
                save(smsAccountCheckIp);
            }
        }
    }

    @Override
    public void updateSmsAccountCheckIp(SmsAccountCheckIpUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();
        SmsAccountCheckIp byId = getById(id);
        if (null == byId) {
            throw new MyException("数据不存在");
        }
        update(new LambdaUpdateWrapper<SmsAccountCheckIp>()
                .eq(SmsAccountCheckIp::getId, id)
                .set(SmsAccountCheckIp::getIp, updateDTO.getIp()));
    }

    @Override
    public void deleteSmsAccountCheckIpByAccount(String account) {
        remove(new LambdaQueryWrapper<SmsAccountCheckIp>()
                .eq(SmsAccountCheckIp::getAccount, account));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSmsAccountCheckIpById(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            removeById(id);

        }
    }
}
