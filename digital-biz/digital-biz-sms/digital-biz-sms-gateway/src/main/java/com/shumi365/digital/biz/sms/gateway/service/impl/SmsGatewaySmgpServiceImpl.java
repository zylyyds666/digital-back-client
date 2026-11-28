package com.shumi365.digital.biz.sms.gateway.service.impl;

import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewaySmgpUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewaySmgp;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewaySmgpMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewaySmgpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 通道smgp接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewaySmgpServiceImpl extends BaseServiceImpl<SmsGatewaySmgpMapper, SmsGatewaySmgp> implements ISmsGatewaySmgpService {

    @Override
    public SmsGatewaySmgp selectByGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            return null;
        }

        return getById(gateway.trim());
    }

    @Override
    public void updateGatewaySmgp(SmsGatewaySmgpUpdateDTO smsGatewaySmgpUpdateDTO) {
        if (null == smsGatewaySmgpUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsGatewaySmgpUpdateDTO.validate();

        String Gateway = smsGatewaySmgpUpdateDTO.getGateway();

        SmsGatewaySmgp smsGatewaySmgp = getById(Gateway);
        if (null == smsGatewaySmgp) {
            throw new MyException("通道不存在");
        }

        smsGatewaySmgp.setAccessIp(smsGatewaySmgpUpdateDTO.getAccessIp());
        smsGatewaySmgp.setAccessPort(smsGatewaySmgpUpdateDTO.getAccessPort());
        smsGatewaySmgp.setClientId(smsGatewaySmgpUpdateDTO.getClientId());
        smsGatewaySmgp.setSharedSecret(smsGatewaySmgpUpdateDTO.getSharedSecret());
        smsGatewaySmgp.setServiceId(smsGatewaySmgpUpdateDTO.getServiceId());
        smsGatewaySmgp.setSpNumber(smsGatewaySmgpUpdateDTO.getSpNumber());
        smsGatewaySmgp.setSocketCount(smsGatewaySmgpUpdateDTO.getSocketCount());
        smsGatewaySmgp.setSpeed(smsGatewaySmgpUpdateDTO.getSpeed());

        updateById(smsGatewaySmgp);
    }
}