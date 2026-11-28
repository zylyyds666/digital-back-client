package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayLabelAddDTO;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayLabelDeleteDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayLabel;

import java.util.List;

/**
 * 通道标签接口
 * @author qun
 */
public interface ISmsGatewayLabelService extends BaseService<SmsGatewayLabel> {

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return List<SysGatewayLabel>
     */
    List<SmsGatewayLabel> selectListByGateway(String gateway);

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return List<String>
     */
    List<String> selectListVoByGateway(String gateway);

    /**
     * 添加
     * @param smsGatewayLabelAddDTO 通道标签
     */
    void addGatewayLabel(SmsGatewayLabelAddDTO smsGatewayLabelAddDTO);

    /**
     * 删除标签
     * @param deleteDTO 删除参数
     */
    void deleteGatewayLabel(SmsGatewayLabelDeleteDTO deleteDTO);

    /**
     * 根据标签名称判断是否唯一
     * @param gateway 通道编号
     * @param label 标签
     * @return
     */
    void checkLabelUnique(String gateway, String label);
}