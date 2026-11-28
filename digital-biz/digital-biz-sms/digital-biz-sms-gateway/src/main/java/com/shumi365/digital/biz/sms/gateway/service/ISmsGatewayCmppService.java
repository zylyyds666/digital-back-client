package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCmppUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayCmpp;


/**
 * 通道cmpp接口
 * @author qun
 */
public interface ISmsGatewayCmppService extends BaseService<SmsGatewayCmpp> {

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return SysGatewayCmpp
     */
    SmsGatewayCmpp selectByGateway(String gateway);

    /**
     * 修改
     * @param smsGatewayCmppUpdateDTO 修改参数
     */
    void updateGatewayCmpp(SmsGatewayCmppUpdateDTO smsGatewayCmppUpdateDTO);
}