package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountLabelAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountLabelDeleteDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountLabel;

import java.util.List;

/**
 * 账号标签接口
 * @author qun
 */
public interface ISmsAccountLabelService extends BaseService<SmsAccountLabel> {

    /**
     * 根据账号获取
     * @param account 账号
     * @return List<SysAccountLabel>
     */
    List<SmsAccountLabel> selectListByAccount(String account);

    /**
     * 根据账号获取
     * @param account 账号
     * @return List<String>
     */
    List<String> selectListVoByAccount(String account);

    /**
     * 添加
     * @param smsAccountLabelAddDTO 账号标签
     */
    void addAccountLabel(SmsAccountLabelAddDTO smsAccountLabelAddDTO);

    /**
     * 删除标签
     * @param deleteDTO 删除参数
     */
    void deleteAccountLabel(SmsAccountLabelDeleteDTO deleteDTO);

    /**
     * 根据标签名称判断是否唯一
     * @param account 账号
     * @param label 标签
     * @return
     */
    void checkLabelUnique(String account, String label);
}