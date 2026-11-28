package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayOperatorUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayOperator;


/**
 * 通道运营商接口
 * @author qun
 */
public interface ISmsGatewayOperatorService extends BaseService<SmsGatewayOperator> {

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return SysGatewayOperator
     */
    SmsGatewayOperator selectByGateway(String gateway);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateGatewayOperator(SmsGatewayOperatorUpdateDTO updateDTO);
}