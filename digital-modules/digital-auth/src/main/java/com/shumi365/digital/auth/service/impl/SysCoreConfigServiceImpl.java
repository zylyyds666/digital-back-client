package com.shumi365.digital.auth.service.impl;

import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.service.ISysCoreConfigService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.enums.ConfigCategoryEnum;
import com.shumi365.digital.core.common.utils.JacksonUtil;
import com.shumi365.digital.core.domain.entity.SysCoreConfig;
import com.shumi365.digital.core.mapper.SysCoreConfigMapper;
import org.springframework.stereotype.Service;

/**
 * 系统参数接口实现
 *
 * @author qun
 */
@Slf4j
@Service
public class SysCoreConfigServiceImpl extends BaseServiceImpl<SysCoreConfigMapper, SysCoreConfig> implements ISysCoreConfigService {


    @Override
    public SysCoreConfig selectByConfigKey(String configKey) {
        return baseMapper.selectByConfigKey(configKey);
    }




}
