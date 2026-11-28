package com.shumi365.digital.record.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsTime;
import com.shumi365.digital.record.sms.domain.query.RecordSmsTimePageQuery;


/**
 * 短信提交记录管理接口
 * @author qun
 */
public interface IRecordSmsTimeService extends BaseService<RecordSmsTime> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<RecordSmsTime>
     */
    PageVo<RecordSmsTime> listByPage(RecordSmsTimePageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return RecordSmsTime
     */
    RecordSmsTime selectById(Long id);
}