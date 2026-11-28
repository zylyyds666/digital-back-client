package com.shumi365.digital.msg.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.msg.domain.entity.SmsPlatform;

/**
 * 短信平台管理接口
 * @author qun
 */
public interface ISmsPlatformService extends BaseService<SmsPlatform> {

    /**
     * 根据平台类型和平台标识查找
     * @param platformType
     * @param smsKey
     * @return
     */
    SmsPlatform selectByPlatformTypeAndSmsKey(String platformType, String smsKey);
}