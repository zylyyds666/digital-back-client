package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusReceiptAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusReceiptUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusReceipt;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsStatusReceiptPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 短信回执状态码接口
 * @author qun
 */
public interface ISmsStatusReceiptService extends BaseService<SmsStatusReceipt> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsStatusReceipt>
     */
    PageVo<SmsStatusReceipt> listByPage(SmsStatusReceiptPageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsStatusReceipt(SmsStatusReceiptAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsStatusReceipt(SmsStatusReceiptUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsStatusReceiptByIds(Long[] ids);
}