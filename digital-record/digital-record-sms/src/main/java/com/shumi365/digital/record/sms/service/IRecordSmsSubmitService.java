package com.shumi365.digital.record.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsSubmit;
import com.shumi365.digital.record.sms.domain.query.RecordSmsSubmitPageQuery;


/**
 * 短信提交记录管理接口
 * @author qun
 */
public interface IRecordSmsSubmitService extends BaseService<RecordSmsSubmit> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<RecordSmsSubmit>
     */
    PageVo<RecordSmsSubmit> listByPage(RecordSmsSubmitPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return RecordSmsSubmit
     */
    RecordSmsSubmit selectById(Long id);
}