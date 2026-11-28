package com.shumi365.digital.biz.sms.gateway.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayLabelAddDTO;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayLabelDeleteDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayLabel;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayLabelMapper;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayLabelService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 通道标签接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayLabelServiceImpl extends BaseServiceImpl<SmsGatewayLabelMapper, SmsGatewayLabel> implements ISmsGatewayLabelService {

    private final SmsGatewayMapper smsGatewayMapper;

    @Override
    public List<SmsGatewayLabel> selectListByGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            return null;
        }

        return list(new LambdaQueryWrapper<SmsGatewayLabel>().eq(SmsGatewayLabel::getGateway, gateway.trim()).orderByAsc(SmsGatewayLabel::getLabel));
    }

    @Override
    public List<String> selectListVoByGateway(String gateway) {
        List<SmsGatewayLabel> list = selectListByGateway(gateway);

        List<String> listVo = new ArrayList<>();
        if (null != list) {
            for (SmsGatewayLabel smsGatewayLabel : list) {
                listVo.add(smsGatewayLabel.getLabel());
            }
        }

        return listVo;
    }

    @Override
    public void addGatewayLabel(SmsGatewayLabelAddDTO smsGatewayLabelAddDTO) {
        if (null == smsGatewayLabelAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        smsGatewayLabelAddDTO.validate();

        String gateway = smsGatewayLabelAddDTO.getGateway();

        SmsGateway smsGateway = smsGatewayMapper.selectById(gateway);
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }
        checkLabelUnique(gateway, smsGatewayLabelAddDTO.getLabel());

        SmsGatewayLabel smsGatewayLabel = new SmsGatewayLabel();
        smsGatewayLabel.setGateway(gateway);
        smsGatewayLabel.setSupplierId(smsGateway.getSupplierId());
        smsGatewayLabel.setLabel(smsGatewayLabelAddDTO.getLabel());

        save(smsGatewayLabel);
    }

    @Override
    public void deleteGatewayLabel(SmsGatewayLabelDeleteDTO deleteDTO) {
        if (null == deleteDTO) {
            throw new MyException("参数不能为空");
        }
        deleteDTO.validate();

        remove(new LambdaQueryWrapper<SmsGatewayLabel>().eq(SmsGatewayLabel::getGateway, StrUtil.trim(deleteDTO.getGateway())).eq(SmsGatewayLabel::getLabel, StrUtil.trim(deleteDTO.getLabel())));
    }

    @Override
    public void checkLabelUnique(String gateway, String label) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SmsGatewayLabel>().eq(StrUtil.isNotBlank(gateway), SmsGatewayLabel::getGateway, StrUtil.trim(gateway)).eq(SmsGatewayLabel::getLabel, StrUtil.trim(label)));
        if (exists) {
            throw new MyException("标签已存在:{}", label);
        }
    }
}