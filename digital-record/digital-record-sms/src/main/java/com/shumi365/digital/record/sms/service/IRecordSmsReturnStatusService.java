package com.shumi365.digital.record.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsReturnStatus;
import com.shumi365.digital.record.sms.domain.query.RecordSmsReturnStatusPageQuery;

/**
 * 短信返回记录管理接口
 * @author qun
 */
public interface IRecordSmsReturnStatusService extends BaseService<RecordSmsReturnStatus> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<RecordSmsReturnStatus>
     */
    PageVo<RecordSmsReturnStatus> listByPage(RecordSmsReturnStatusPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return RecordSmsReturnStatus
     */
    RecordSmsReturnStatus selectById(Long id);
}