package com.shumi365.digital.biz.sms.gateway.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayOperatorUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayOperator;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayOperatorMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayOperatorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 通道运营商接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayOperatorServiceImpl extends BaseServiceImpl<SmsGatewayOperatorMapper, SmsGatewayOperator> implements ISmsGatewayOperatorService {

    @Override
    public SmsGatewayOperator selectByGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            return null;
        }

        return getById(gateway.trim());
    }

    @Override
    public void updateGatewayOperator(SmsGatewayOperatorUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsGatewayOperator smsGatewayOperator = getById(updateDTO.getGateway());
        if (null == smsGatewayOperator) {
            throw new MyException("通道不存在");
        }

        BeanUtil.copyProperties(updateDTO, smsGatewayOperator, "gateway");

        updateById(smsGatewayOperator);
    }
}