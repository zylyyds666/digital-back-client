package com.shumi365.digital.msg.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.msg.domain.entity.SmsTemplate;

/**
 * 短信模板管理接口
 * @author qun
 */
public interface ISmsTemplateService extends BaseService<SmsTemplate> {

    /**
     * 根据模板编号查询
     * @param templateCode
     * @return
     */
    SmsTemplate selectByTemplateCode(String templateCode);
}