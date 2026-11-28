package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewaySmgpUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewaySmgp;


/**
 * 通道smgp接口
 * @author qun
 */
public interface ISmsGatewaySmgpService extends BaseService<SmsGatewaySmgp> {

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return SysGatewaySmgp
     */
    SmsGatewaySmgp selectByGateway(String gateway);

    /**
     * 修改
     * @param smsGatewaySmgpUpdateDTO 修改参数
     */
    void updateGatewaySmgp(SmsGatewaySmgpUpdateDTO smsGatewaySmgpUpdateDTO);
}