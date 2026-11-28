package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountAreaAddDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountArea;
import com.shumi365.digital.biz.sms.account.domain.vo.SmsAccountAreaVo;

import java.util.List;

/**
 * 账号地区接口
 * @author qun
 */
public interface ISmsAccountAreaService extends BaseService<SmsAccountArea> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return List<SysAccountArea>
     */
    List<SmsAccountArea> selectListByAccount(String account);

    /**
     * 根据账号获取
     * @param account 账号
     * @return AccountAreaVo
     */
    SmsAccountAreaVo selectVoByAccount(String account);

    /**
     * 设置账号地区
     * @param smsAccountAreaAddDTO 账号地区
     */
    void setupAccountArea(SmsAccountAreaAddDTO smsAccountAreaAddDTO);
}