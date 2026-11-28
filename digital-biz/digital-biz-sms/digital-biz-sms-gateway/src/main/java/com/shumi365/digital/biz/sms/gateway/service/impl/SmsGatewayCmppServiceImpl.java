package com.shumi365.digital.biz.sms.gateway.service.impl;

import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCmppUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayCmpp;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayCmppMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayCmppService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 通道cmpp接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayCmppServiceImpl extends BaseServiceImpl<SmsGatewayCmppMapper, SmsGatewayCmpp> implements ISmsGatewayCmppService {

    @Override
    public SmsGatewayCmpp selectByGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            return null;
        }

        return getById(gateway.trim());
    }

    @Override
    public void updateGatewayCmpp(SmsGatewayCmppUpdateDTO smsGatewayCmppUpdateDTO) {
        if (null == smsGatewayCmppUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsGatewayCmppUpdateDTO.validate();

        String Gateway = smsGatewayCmppUpdateDTO.getGateway();

        SmsGatewayCmpp smsGatewayCmpp = getById(Gateway);
        if (null == smsGatewayCmpp) {
            throw new MyException("通道不存在");
        }

        smsGatewayCmpp.setAccessIp(smsGatewayCmppUpdateDTO.getAccessIp());
        smsGatewayCmpp.setAccessPort(smsGatewayCmppUpdateDTO.getAccessPort());
        smsGatewayCmpp.setSpId(smsGatewayCmppUpdateDTO.getSpId());
        smsGatewayCmpp.setUserName(smsGatewayCmppUpdateDTO.getUserName());
        smsGatewayCmpp.setSharedSecret(smsGatewayCmppUpdateDTO.getSharedSecret());
        smsGatewayCmpp.setServiceId(smsGatewayCmppUpdateDTO.getServiceId());
        smsGatewayCmpp.setSrcId(smsGatewayCmppUpdateDTO.getSrcId());
        smsGatewayCmpp.setSocketCount(smsGatewayCmppUpdateDTO.getSocketCount());
        smsGatewayCmpp.setSpeed(smsGatewayCmppUpdateDTO.getSpeed());

        updateById(smsGatewayCmpp);
    }
}