package com.shumi365.digital.biz.sms.gateway.service.impl;

import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCheckIpAddBatchDTO;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCheckIpAddDTO;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayCheckIpUpdateDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayCheckIp;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayCheckIpMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayCheckIpService;
import com.shumi365.digital.core.common.utils.IpUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 通道绑定ip接口实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayCheckIpServiceImpl extends BaseServiceImpl<SmsGatewayCheckIpMapper, SmsGatewayCheckIp> implements ISmsGatewayCheckIpService {

    @Override
    public List<SmsGatewayCheckIp> selectListByGateway(String gateway) {
        return baseMapper.selectList(new LambdaQueryWrapper<SmsGatewayCheckIp>()
                .eq(SmsGatewayCheckIp::getGateway, gateway)
                .orderByDesc(SmsGatewayCheckIp::getCreateTime));
    }

    @Override
    public void addSmsGatewayCheckIp(SmsGatewayCheckIpAddDTO smsGatewayCheckIpAddDTO) {
        if (null == smsGatewayCheckIpAddDTO) {
            throw new MyException("参数不能为空");
        }

        smsGatewayCheckIpAddDTO.validate();

        SmsGatewayCheckIp smsGatewayCheckIp = new SmsGatewayCheckIp();
        smsGatewayCheckIp.setGateway(smsGatewayCheckIpAddDTO.getGateway());
        smsGatewayCheckIp.setSupplierId(smsGatewayCheckIpAddDTO.getSupplierId());
        smsGatewayCheckIp.setIp(smsGatewayCheckIpAddDTO.getIp());

        baseMapper.insert(smsGatewayCheckIp);
    }

    @Override
    public void updateSmsGatewayCheckIp(SmsGatewayCheckIpUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();
        SmsGatewayCheckIp byId = getById(id);
        if (null == byId) {
            throw new MyException("数据不存在");
        }
        update(new LambdaUpdateWrapper<SmsGatewayCheckIp>()
                .eq(SmsGatewayCheckIp::getId, id)
                .set(SmsGatewayCheckIp::getIp, updateDTO.getIp()));
    }

    @Override
    public void addBatchSmsGatewayCheckIp(SmsGatewayCheckIpAddBatchDTO addBatchDTO) {
        String gateway = addBatchDTO.getGateway();
        Long supplierId = addBatchDTO.getSupplierId();
        List<String> ips = addBatchDTO.getIps();
        if (!ArrayUtil.isEmpty(ips)) {
            for (String ip : ips) {
                if (!IpUtil.isValidIpv4(ip)) {
                    throw new MyException("ip格式错误：" + ip);
                }
                SmsGatewayCheckIp smsGatewayCheckIp = new SmsGatewayCheckIp();
                smsGatewayCheckIp.setGateway(gateway);
                smsGatewayCheckIp.setSupplierId(supplierId);
                smsGatewayCheckIp.setIp(ip);
                save(smsGatewayCheckIp);
            }
        }
    }

    @Override
    public void deleteSmsGatewayCheckIpByGateway(String gateway) {
        remove(new LambdaQueryWrapper<SmsGatewayCheckIp>()
                .eq(SmsGatewayCheckIp::getGateway, gateway));
    }

    @Override
    public void deleteSmsGatewayCheckIpById(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            removeById(id);

        }
    }
}
