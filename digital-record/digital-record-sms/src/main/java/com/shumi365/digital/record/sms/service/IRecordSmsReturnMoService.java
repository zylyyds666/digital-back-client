package com.shumi365.digital.record.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsReturnMo;
import com.shumi365.digital.record.sms.domain.query.RecordSmsReturnMoPageQuery;

/**
 * 短信返回上行记录管理接口
 * @author qun
 */
public interface IRecordSmsReturnMoService extends BaseService<RecordSmsReturnMo> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<RecordSmsReturnMo>
     */
    PageVo<RecordSmsReturnMo> listByPage(RecordSmsReturnMoPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return RecordSmsReturnMo
     */
    RecordSmsReturnMo selectById(Long id);
}