package com.shumi365.digital.biz.sms.gateway.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayAddDTO;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import com.shumi365.digital.biz.sms.gateway.domain.query.SmsGatewayPageQuery;


/**
 * 通道接口
 * @author qun
 */
public interface ISmsGatewayService extends BaseService<SmsGateway> {

    /**
     * 分页查询
     * @param smsGatewayPageQuery 查询
     * @return PageVo<SysGateway>
     */
    PageVo<SmsGateway> listByPage(SmsGatewayPageQuery smsGatewayPageQuery);

    /**
     * 根据通道获取
     * @param gateway 通道
     * @return SysGateway
     */
    SmsGateway selectByGateway(String gateway);

    /**
     * 查询最小未使用的账号
     * @return 账号
     */
    String queryMinUnusedGateway();

    /**
     * 添加
     * @param smsGatewayAddDTO 添加参数
     */
    void addGateway(SmsGatewayAddDTO smsGatewayAddDTO);

    /**
     * 修改
     * @param smsGatewayUpdateDTO 修改参数
     */
    void updateGateway(SmsGatewayUpdateDTO smsGatewayUpdateDTO);

    /**
     * 启用
     * @param gateway 通道
     */
    void enableGateway(String gateway);

    /**
     * 禁用
     * @param gateway 通道
     */
    void disableGateway(String gateway);
}