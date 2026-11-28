package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayHttpUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayHttp;


/**
 * 通道http接口
 * @author qun
 */
public interface ISmsGatewayHttpService extends BaseService<SmsGatewayHttp> {

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return SysGatewayHttp
     */
    SmsGatewayHttp selectByGateway(String gateway);

    /**
     * 修改
     * @param smsGatewayHttpUpdateDTO 修改参数
     */
    void updateGatewayHttp(SmsGatewayHttpUpdateDTO smsGatewayHttpUpdateDTO);
}