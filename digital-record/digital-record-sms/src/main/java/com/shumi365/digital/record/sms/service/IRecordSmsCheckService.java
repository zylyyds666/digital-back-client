package com.shumi365.digital.record.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsCheck;
import com.shumi365.digital.record.sms.domain.query.RecordSmsCheckPageQuery;

/**
 * 短信审核记录管理接口
 * @author qun
 */
public interface IRecordSmsCheckService extends BaseService<RecordSmsCheck> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<RecordSmsCheck>
     */
    PageVo<RecordSmsCheck> listByPage(RecordSmsCheckPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return RecordSmsCheck
     */
    RecordSmsCheck selectById(Long id);
}