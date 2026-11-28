package com.shumi365.digital.auth.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.domain.entity.SysCoreConfig;


/**
 * 系统参数接口
 *
 * @author qun
 */
public interface ISysCoreConfigService extends BaseService<SysCoreConfig> {



    /**
     * 根据configKey获取
     *
     * @param configKey
     * @return
     */
    SysCoreConfig selectByConfigKey(String configKey);





}
