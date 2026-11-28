package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCheckIpAddBatchDTO;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCheckIpAddDTO;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCheckIpUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayCheckIp;

import java.util.List;

/**
 * 通道绑定ip接口
 */
public interface ISmsGatewayCheckIpService extends BaseService<SmsGatewayCheckIp> {
    /**
     * 根据通道编号查询绑定ip
     * @param gateway
     * @return
     */
    List<SmsGatewayCheckIp> selectListByGateway(String gateway);
    /**
     * 添加
     *
     * @param
     */
    void addSmsGatewayCheckIp(SmsGatewayCheckIpAddDTO smsGatewayCheckIpAddDTO);

    /**
     * 修改
     * @param
     */
    void updateSmsGatewayCheckIp(SmsGatewayCheckIpUpdateDTO updateDTO);


    /**
     * 批量添加
     *
     * @param addBatchDTO 添加参数
     */
    void addBatchSmsGatewayCheckIp(SmsGatewayCheckIpAddBatchDTO addBatchDTO);


    /**
     * 根据通道编号删除
     *
     * @param
     */
    void deleteSmsGatewayCheckIpByGateway(String gateway);


    /**
     * 根据id删除
     *
     * @param ids
     */
    void deleteSmsGatewayCheckIpById(Long[] ids);
}
