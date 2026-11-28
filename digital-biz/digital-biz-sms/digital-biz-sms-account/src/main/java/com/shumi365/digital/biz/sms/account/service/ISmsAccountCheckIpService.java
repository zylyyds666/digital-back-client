package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpAddBatchDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountCheckIp;
import com.shumi365.digital.core.base.BaseService;

import java.util.List;

/**
 * 客户账号绑定IP接口
 */
public interface ISmsAccountCheckIpService extends BaseService<SmsAccountCheckIp> {

    /**
     * 根据客户账号查询绑定ip
     * @param account 长啊后
     * @return 列表
     */
    List<SmsAccountCheckIp> selectListByAccount(String account);
    /**
     * 添加
     *
     * @param addDTO 添加参数
     */
    void addSmsAccountCheckIp(SmsAccountCheckIpAddDTO addDTO);

    /**
     * 批量添加
     *
     * @param addBatchDTO 添加参数
     */
    void addBatchSmsAccountCheckIp(SmsAccountCheckIpAddBatchDTO addBatchDTO);

    /**
     * 修改
     * @param smsAccountCheckIpUpdateDTO
     */
    void updateSmsAccountCheckIp(SmsAccountCheckIpUpdateDTO smsAccountCheckIpUpdateDTO);


    /**
     * 根据客户账号删除
     *
     * @param account
     */
    void deleteSmsAccountCheckIpByAccount(String account);


    /**
     * 根据id删除
     *
     * @param ids
     */
    void deleteSmsAccountCheckIpById(Long[] ids);

}
