package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.domain.vo.DigitalAreaVo;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayAreaAddDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayArea;

import java.util.List;

/**
 * 通道地区接口
 * @author qun
 */
public interface ISmsGatewayAreaService extends BaseService<SmsGatewayArea> {

    /**
     * 根据通道编号获取
     * @param gateway 通道编号
     * @return List<SysGatewayArea>
     */
    List<SmsGatewayArea> selectListByGateway(String gateway);

    /**
     * 根据通道编号获取
     * @param gateway 通道编号
     * @return GatewayAreaVo
     */
    DigitalAreaVo selectVoByGateway(String gateway);

    /**
     * 设置通道地区
     * @param smsGatewayAreaAddDTO 通道地区
     */
    void setupGatewayArea(SmsGatewayAreaAddDTO smsGatewayAreaAddDTO);
}