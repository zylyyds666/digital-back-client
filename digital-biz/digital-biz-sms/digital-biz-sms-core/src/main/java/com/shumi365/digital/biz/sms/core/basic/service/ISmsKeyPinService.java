package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeyPinAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeyPinUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeyPin;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsKeyPinPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 验证码接口
 * @author qun
 */
public interface ISmsKeyPinService extends BaseService<SmsKeyPin> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsKeyPin>
     */
    PageVo<SmsKeyPin> listByPage(SmsKeyPinPageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsKeyPin(SmsKeyPinAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsKeyPin(SmsKeyPinUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsKeyPinByIds(Long[] ids);
}