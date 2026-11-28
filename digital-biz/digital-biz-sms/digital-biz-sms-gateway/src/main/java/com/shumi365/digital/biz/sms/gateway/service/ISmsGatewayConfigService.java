package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayConfigUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayConfig;


/**
 * 通道配置接口
 * @author qun
 */
public interface ISmsGatewayConfigService extends BaseService<SmsGatewayConfig> {

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return SysGatewayConfig
     */
    SmsGatewayConfig selectByGateway(String gateway);

    /**
     * 修改
     * @param smsGatewayConfigUpdateDTO 配置参数
     */
    void updateGatewayConfig(SmsGatewayConfigUpdateDTO smsGatewayConfigUpdateDTO);
}