package com.shumi365.digital.biz.sms.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.*;
import com.shumi365.digital.biz.sms.account.domain.query.SmsAccountPageQuery;
import com.shumi365.digital.biz.sms.account.mapper.*;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountCmppService;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountHttpService;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.CustomProtocolTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.IpUtil;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.core.common.utils.PasswordUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 接口账号接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountServiceImpl extends BaseServiceImpl<SmsAccountMapper, SmsAccount> implements ISmsAccountService {

    private final SmsAccountConfigMapper smsAccountConfigMapper;

    private final SmsAccountOperatorMapper smsAccountOperatorMapper;

    private final SmsAccountPushMapper smsAccountPushMapper;

    private final SmsAccountCheckIpMapper smsAccountCheckIpMapper;

    private final ISmsAccountCmppService smsAccountCmppService;

    private final ISmsAccountHttpService smsAccountHttpService;


    @Override
    public PageVo<SmsAccount> listByPage(SmsAccountPageQuery smsAccountPageQuery) {
        Page<SmsAccount> page = this.page(smsAccountPageQuery.toPage(), smsAccountPageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsAccount selectByAccount(String account) {
        return baseMapper.selectById(account);
    }

    @Override
    public List<SmsAccount> listByCustomerId(Long customerId) {
        if (null == customerId) {
            return null;
        }

        return lambdaQuery()
                .eq(SmsAccount::getCustomerId, customerId)
                .list();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public synchronized void addAccount(SmsAccountAddDTO smsAccountAddDTO, Long routerId) {
        if (null == smsAccountAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        smsAccountAddDTO.validate();

        Long customerId = smsAccountAddDTO.getCustomerId();
        String account = "";

        int pushReportStatus = 1; // 推送状态报告状态：0-启用 1-禁用
        int pushMoStatus = 1; // 推送上行状态：0-启用 1-禁用

        // 协议类型
        String protocolType = smsAccountAddDTO.getProtocolType();
        if (CustomProtocolTypeEnum.cmpp20.getValue().equals(protocolType)) {
            pushReportStatus = 0;
            pushMoStatus = 0;

            account = smsAccountCmppService.queryMinUnusedAccount();

            SmsAccountCmpp smsAccountCmpp = new SmsAccountCmpp();
            smsAccountCmpp.setCustomerId(customerId);
            smsAccountCmpp.setAccount(account);
            smsAccountCmpp.setSharedSecret(PasswordUtil.randomPasswordApi());
            smsAccountCmpp.setSrcId(smsAccountAddDTO.getSrcId());
            smsAccountCmpp.setSocketCount(smsAccountAddDTO.getSocketCount());
            smsAccountCmpp.setSpeed(smsAccountAddDTO.getSpeed());

            smsAccountCmppService.save(smsAccountCmpp);
        } else if (CustomProtocolTypeEnum.http.getValue().equals(protocolType)) {
            account = smsAccountHttpService.queryMinUnusedAccount();

            SmsAccountHttp smsAccountHttp = new SmsAccountHttp();
            smsAccountHttp.setCustomerId(customerId);
            smsAccountHttp.setAccount(account);
            smsAccountHttp.setPassword(PasswordUtil.randomPasswordApi());

            smsAccountHttpService.save(smsAccountHttp);
        } else {
            throw new MyException("不支持的协议类型：" + protocolType);
        }
        //业务类型
        String businessType = smsAccountAddDTO.getBusinessType();

        // 基础信息
        SmsAccount smsAccount = new SmsAccount();
        smsAccount.setCustomerId(customerId);
        smsAccount.setAccount(account);
        smsAccount.setAccountName(smsAccountAddDTO.getAccountName());
        smsAccount.setProductCode(smsAccountAddDTO.getProductCode());
        smsAccount.setBusinessType(businessType);
        smsAccount.setProtocolType(protocolType);
        smsAccount.setStatus(0);
        smsAccount.setRouterId(routerId);
        this.save(smsAccount);

        // 运营商配置
        SmsAccountOperator smsAccountOperator = new SmsAccountOperator();
        smsAccountOperator.setCustomerId(customerId);
        smsAccountOperator.setAccount(account);
        smsAccountOperator.setStatusCm(0);
        smsAccountOperator.setStatusCu(0);
        smsAccountOperator.setStatusCt(0);
        smsAccountOperatorMapper.insert(smsAccountOperator);

        // 属性配置
        SmsAccountConfig smsAccountConfig = new SmsAccountConfig();
        smsAccountConfig.setCustomerId(customerId);
        smsAccountConfig.setAccount(account);
        smsAccountConfig.setSignType(1);
        smsAccountConfig.setAuditingType(1);
        smsAccountConfigMapper.insert(smsAccountConfig);

        // 推送配置
        SmsAccountPush smsAccountPush = new SmsAccountPush();

        smsAccountPush.setCustomerId(customerId);
        smsAccountPush.setAccount(account);
        smsAccountPush.setPushReportStatus(pushReportStatus);
        smsAccountPush.setPushMoStatus(pushMoStatus);
        smsAccountPush.setPushSignStatus(1);
        smsAccountPush.setPushTemplateStatus(1);
        smsAccountPush.setPushType("0");
        smsAccountPush.setDestReportType(0);
        smsAccountPush.setDestMoType(0);
        smsAccountPushMapper.insert(smsAccountPush);

        List<String> checkIps = smsAccountAddDTO.getCheckIps();
        if (CollUtil.isNotEmpty(checkIps)) {
            for (String ip : checkIps) {
                if (!IpUtil.isValidIpv4(ip)) {
                    throw new MyException("ip格式错误：" + ip);
                }

                SmsAccountCheckIp smsAccountCheckIp = new SmsAccountCheckIp();
                smsAccountCheckIp.setCustomerId(customerId);
                smsAccountCheckIp.setAccount(account);
                smsAccountCheckIp.setIp(ip);
                smsAccountCheckIpMapper.insert(smsAccountCheckIp);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateAccount(SmsAccountUpdateDTO smsAccountUpdateDTO) {
        if (null == smsAccountUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        smsAccountUpdateDTO.validate();

        String account = smsAccountUpdateDTO.getAccount();

        SmsAccount smsAccount = getById(account);
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }

        smsAccount.setAccountName(smsAccountUpdateDTO.getAccountName());

        updateById(smsAccount);
    }

    @Override
    public void enableAccount(String account) {
        if (StringUtils.isBlank(account)) {
            throw new MyException("参数不能为空");
        }

        SmsAccount smsAccount = getById(account);
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }

        if (1 == smsAccount.getStatus()) {
            smsAccount.setStatus(0);
            updateById(smsAccount);
        }
    }

    @Override
    public void disableAccount(String account) {
        if (StringUtils.isBlank(account)) {
            throw new MyException("参数不能为空");
        }

        SmsAccount smsAccount = getById(account);
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }

        if (0 == smsAccount.getStatus()) {
            smsAccount.setStatus(1);
            updateById(smsAccount);
        }
    }

    @Override
    public void resetAccountPassword(String account) {
        if (StringUtils.isBlank(account)) {
            throw new MyException("接口账号不能为空");
        }

        SmsAccount smsAccount = getById(account);
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }

        String protocolType = smsAccount.getProtocolType();
        if (CustomProtocolTypeEnum.cmpp20.getValue().equals(protocolType)) {
            smsAccountCmppService.resetAccountPassword(account);
        } else if (CustomProtocolTypeEnum.http.getValue().equals(protocolType)) {
            smsAccountCmppService.resetAccountPassword(account);
        } else {
            throw new MyException("不支持的协议：" + protocolType);
        }
    }

    @Override
    public List<SmsAccount> selectListByCustomerId(Long customerId) {

        if (null == customerId) {
            return null;
        }

        return baseMapper.selectList(new LambdaQueryWrapper<SmsAccount>().eq(SmsAccount::getCustomerId, customerId));
    }



}
