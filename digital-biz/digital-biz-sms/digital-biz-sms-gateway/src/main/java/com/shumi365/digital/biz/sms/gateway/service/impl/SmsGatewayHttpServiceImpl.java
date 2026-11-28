package com.shumi365.digital.biz.sms.gateway.service.impl;

import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayHttpUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayHttp;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayHttpMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayHttpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 通道http接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayHttpServiceImpl extends BaseServiceImpl<SmsGatewayHttpMapper, SmsGatewayHttp> implements ISmsGatewayHttpService {

    @Override
    public SmsGatewayHttp selectByGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            return null;
        }

        return getById(gateway.trim());
    }

    @Override
    public void updateGatewayHttp(SmsGatewayHttpUpdateDTO smsGatewayHttpUpdateDTO) {
        if (null == smsGatewayHttpUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsGatewayHttpUpdateDTO.validate();

        String Gateway = smsGatewayHttpUpdateDTO.getGateway();

        SmsGatewayHttp smsGatewayHttp = getById(Gateway);
        if (null == smsGatewayHttp) {
            throw new MyException("通道不存在");
        }

        smsGatewayHttp.setAccessUrl(smsGatewayHttpUpdateDTO.getAccessUrl());
        smsGatewayHttp.setUserName(smsGatewayHttpUpdateDTO.getUserName());
        smsGatewayHttp.setPassword(smsGatewayHttpUpdateDTO.getGateway());
        updateById(smsGatewayHttp);
    }
}