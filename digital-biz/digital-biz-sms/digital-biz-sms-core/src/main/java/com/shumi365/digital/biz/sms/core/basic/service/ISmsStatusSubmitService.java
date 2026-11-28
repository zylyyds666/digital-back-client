package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusSubmitAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusSubmitUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusSubmit;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsStatusSubmitPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 短信提交状态码接口
 * @author qun
 */
public interface ISmsStatusSubmitService extends BaseService<SmsStatusSubmit> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsStatusSubmit>
     */
    PageVo<SmsStatusSubmit> listByPage(SmsStatusSubmitPageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsStatusSubmit(SmsStatusSubmitAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsStatusSubmit(SmsStatusSubmitUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsStatusSubmitByIds(Long[] ids);
}