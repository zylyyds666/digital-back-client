package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewaySgipUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewaySgip;


/**
 * 通道sgip接口
 * @author qun
 */
public interface ISmsGatewaySgipService extends BaseService<SmsGatewaySgip> {

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return SysGatewaySgip
     */
    SmsGatewaySgip selectByGateway(String gateway);

    /**
     * 修改
     * @param smsGatewaySgipUpdateDTO 修改参数
     */
    void updateGatewaySgip(SmsGatewaySgipUpdateDTO smsGatewaySgipUpdateDTO);
}