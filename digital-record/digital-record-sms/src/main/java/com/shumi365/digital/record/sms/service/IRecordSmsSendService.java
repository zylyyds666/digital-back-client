package com.shumi365.digital.record.sms.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsSend;
import com.shumi365.digital.record.sms.domain.query.RecordSmsSendPageQuery;


/**
 * 短信发送记录管理接口
 * @author qun
 */
public interface IRecordSmsSendService extends BaseService<RecordSmsSend> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<RecordSmsSend>
     */
    PageVo<RecordSmsSend> listByPage(RecordSmsSendPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return RecordSmsSend
     */
    RecordSmsSend selectById(Long id);
}