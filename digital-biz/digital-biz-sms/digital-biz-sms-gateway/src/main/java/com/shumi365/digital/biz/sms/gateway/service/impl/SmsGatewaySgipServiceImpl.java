package com.shumi365.digital.biz.sms.gateway.service.impl;

import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewaySgipUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewaySgip;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewaySgipMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewaySgipService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 通道sgip接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewaySgipServiceImpl extends BaseServiceImpl<SmsGatewaySgipMapper, SmsGatewaySgip> implements ISmsGatewaySgipService {

    @Override
    public SmsGatewaySgip selectByGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            return null;
        }

        return getById(gateway.trim());
    }

    @Override
    public void updateGatewaySgip(SmsGatewaySgipUpdateDTO smsGatewaySgipUpdateDTO) {
        if (null == smsGatewaySgipUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsGatewaySgipUpdateDTO.validate();

        String Gateway = smsGatewaySgipUpdateDTO.getGateway();

        SmsGatewaySgip smsGatewaySgip = getById(Gateway);
        if (null == smsGatewaySgip) {
            throw new MyException("通道不存在");
        }

        smsGatewaySgip.setAccessIp(smsGatewaySgipUpdateDTO.getAccessIp());
        smsGatewaySgip.setAccessPort(smsGatewaySgipUpdateDTO.getAccessPort());
        smsGatewaySgip.setCorpId(smsGatewaySgipUpdateDTO.getCorpId());
        smsGatewaySgip.setLoginName(smsGatewaySgipUpdateDTO.getLoginName());
        smsGatewaySgip.setLoginPassword(smsGatewaySgipUpdateDTO.getLoginPassword());
        smsGatewaySgip.setServiceType(smsGatewaySgipUpdateDTO.getServiceType());
        smsGatewaySgip.setSpNumber(smsGatewaySgipUpdateDTO.getSpNumber());
        smsGatewaySgip.setNodeId(smsGatewaySgipUpdateDTO.getNodeId());
        smsGatewaySgip.setSocketCount(smsGatewaySgipUpdateDTO.getSocketCount());
        smsGatewaySgip.setSpeed(smsGatewaySgipUpdateDTO.getSpeed());
        smsGatewaySgip.setEgressIp(smsGatewaySgipUpdateDTO.getEgressIp());
        smsGatewaySgip.setSpIp(smsGatewaySgipUpdateDTO.getSpIp());
        smsGatewaySgip.setSpPort(smsGatewaySgipUpdateDTO.getSpPort());

        updateById(smsGatewaySgip);
    }
}