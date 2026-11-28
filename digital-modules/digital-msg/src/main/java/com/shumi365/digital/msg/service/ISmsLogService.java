package com.shumi365.digital.msg.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.msg.domain.entity.SmsLog;
import com.shumi365.digital.msg.domain.query.SmsLogPageQuery;
import com.shumi365.digital.msg.domain.vo.SmsLogVo;

/**
 * 短信日志管理接口
 * @author qun
 */
public interface ISmsLogService extends BaseService<SmsLog> {

    /**
     * 分页查询
     * @param pageQuery
     * @return
     */
    PageVo<SmsLogVo> listByPage(SmsLogPageQuery pageQuery);

    /**
     * 根据id获取详情
     * @param id
     * @return
     */
    SmsLogVo selectSmsLogById(Long id);
}