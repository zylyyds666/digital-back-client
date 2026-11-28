package com.shumi365.digital.biz.sms.gateway.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayConfigUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayConfig;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayConfigMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayConfigService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 通道配置接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayConfigServiceImpl extends BaseServiceImpl<SmsGatewayConfigMapper, SmsGatewayConfig> implements ISmsGatewayConfigService {

    @Override
    public SmsGatewayConfig selectByGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            return null;
        }

        return getById(gateway.trim());
    }

    @Override
    public void updateGatewayConfig(SmsGatewayConfigUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsGatewayConfig smsGatewayConfig = getById(updateDTO.getGateway());
        if (null == smsGatewayConfig) {
            throw new MyException("通道不存在");
        }

        BeanUtil.copyProperties(updateDTO, smsGatewayConfig, "gateway");

        updateById(smsGatewayConfig);
    }
}