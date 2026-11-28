package com.shumi365.digital.biz.sms.account.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.domain.query.SmsAccountPageQuery;

import java.util.List;


/**
 * 接口账号接口
 * @author qun
 */
public interface ISmsAccountService extends BaseService<SmsAccount> {

    /**
     * 分页查询
     * @param smsAccountPageQuery 查询
     * @return PageVo<SysAccount>
     */
    PageVo<SmsAccount> listByPage(SmsAccountPageQuery smsAccountPageQuery);

    /**
     * 根据账号获取
     * @param account 账号
     * @return SysAccount
     */
    SmsAccount selectByAccount(String account);

    /**
     * 根据客户ID查询账号列表
     * @param customerId 客户ID
     * @return 账号列表
     */
    List<SmsAccount> listByCustomerId(Long customerId);

    /**
     * 添加
     * @param smsAccountAddDTO 添加账号
     */
    void addAccount(SmsAccountAddDTO smsAccountAddDTO, Long routerId);

    /**
     * 修改
     * @param smsAccountUpdateDTO 修改账号
     */
    void updateAccount(SmsAccountUpdateDTO smsAccountUpdateDTO);

    /**
     * 启用
     * @param account 账号
     */
    void enableAccount(String account);

    /**
     * 禁用
     * @param account 账号
     */
    void disableAccount(String account);

    /**
     * 重置密码
     * @param account 账号
     */
    void resetAccountPassword(String account);

    /**
     * 根据客户id查询
     * @param customerId
     * @return
     */
    List<SmsAccount> selectListByCustomerId(Long customerId);
}
