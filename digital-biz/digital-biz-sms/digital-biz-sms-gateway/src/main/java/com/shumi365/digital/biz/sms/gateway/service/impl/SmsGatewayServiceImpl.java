package com.shumi365.digital.biz.sms.gateway.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.gateway.domain.dto.*;
import com.shumi365.digital.biz.sms.gateway.domain.entity.*;
import com.shumi365.digital.biz.sms.gateway.domain.query.SmsGatewayPageQuery;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayMapper;
import com.shumi365.digital.biz.sms.gateway.service.*;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.DictEnum;
import com.shumi365.digital.core.common.enums.ProtocolTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.IpUtil;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.service.ISysDictDataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 通道接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayServiceImpl extends BaseServiceImpl<SmsGatewayMapper, SmsGateway> implements ISmsGatewayService {

    private final ISmsGatewayOperatorService smsGatewayOperatorService;

    private final ISmsGatewayConfigService smsGatewayConfigService;

    private final ISmsGatewayCmppService smsGatewayCmppService;

    private final ISmsGatewaySgipService smsGatewaySgipService;

    private final ISmsGatewaySmgpService smsGatewaySmgpService;

    private final ISmsGatewayHttpService smsGatewayHttpService;

    private final ISysDictDataService sysDictDataService;

    private final ISmsGatewayCheckIpService smsGatewayCheckIpService;

    @Override
    public PageVo<SmsGateway> listByPage(SmsGatewayPageQuery smsGatewayPageQuery) {
        Page<SmsGateway> page = this.page(smsGatewayPageQuery.toPage(), smsGatewayPageQuery.toLambdaQueryWrapper());
        convertDict(page.getRecords());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsGateway selectByGateway(String gateway) {
        SmsGateway smsGateway = baseMapper.selectById(gateway);
        convertDict(smsGateway);
        return smsGateway;
    }

    @Override
    public String queryMinUnusedGateway() {
        String gateway = baseMapper.selectMaxGateway();
        if (StringUtils.isBlank(gateway)) {
            gateway = "2001";
        } else {
            try {
                gateway = String.valueOf(Integer.parseInt(gateway) + 1);
            } catch (Exception e) {
                throw new MyException("生成通道编号异常");
            }
        }

        return gateway;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addGateway(SmsGatewayAddDTO smsGatewayAddDTO) {
        if (null == smsGatewayAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        smsGatewayAddDTO.validate();

        Long supplierId = smsGatewayAddDTO.getSupplierId();
        String gateway = queryMinUnusedGateway();

        // 协议
        String protocolType = smsGatewayAddDTO.getProtocolType();
        if (ProtocolTypeEnum.cmpp20.getValue().equals(protocolType) || ProtocolTypeEnum.cmpp30.getValue().equals(protocolType)) {
            SmsGatewayCmppAddDTO cmppProtocol = smsGatewayAddDTO.getCmppProtocol();
            SmsGatewayCmpp smsGatewayCmpp = new SmsGatewayCmpp();

            smsGatewayCmpp.setSupplierId(supplierId);
            smsGatewayCmpp.setGateway(gateway);
            smsGatewayCmpp.setAccessIp(cmppProtocol.getAccessIp());
            smsGatewayCmpp.setAccessPort(cmppProtocol.getAccessPort());
            smsGatewayCmpp.setSpId(cmppProtocol.getSpId());
            smsGatewayCmpp.setUserName(cmppProtocol.getUserName());
            smsGatewayCmpp.setSharedSecret(cmppProtocol.getSharedSecret());
            smsGatewayCmpp.setServiceId(cmppProtocol.getServiceId());
            smsGatewayCmpp.setSrcId(cmppProtocol.getSrcId());
            smsGatewayCmpp.setSocketCount(cmppProtocol.getSocketCount());
            smsGatewayCmpp.setSpeed(cmppProtocol.getSpeed());
            smsGatewayCmppService.save(smsGatewayCmpp);
        } else if (ProtocolTypeEnum.sgip.getValue().equals(protocolType)) {
            SmsGatewaySgipAddDTO sgipProtocol = smsGatewayAddDTO.getSgipProtocol();
            SmsGatewaySgip smsGatewaySgip = new SmsGatewaySgip();

            smsGatewaySgip.setSupplierId(supplierId);
            smsGatewaySgip.setGateway(gateway);
            smsGatewaySgip.setAccessIp(sgipProtocol.getAccessIp());
            smsGatewaySgip.setAccessPort(sgipProtocol.getAccessPort());
            smsGatewaySgip.setCorpId(sgipProtocol.getCorpId());
            smsGatewaySgip.setLoginName(sgipProtocol.getLoginName());
            smsGatewaySgip.setLoginPassword(sgipProtocol.getLoginPassword());
            smsGatewaySgip.setServiceType(sgipProtocol.getServiceType());
            smsGatewaySgip.setSpNumber(sgipProtocol.getSpNumber());
            smsGatewaySgip.setNodeId(sgipProtocol.getNodeId());
            smsGatewaySgip.setSocketCount(sgipProtocol.getSocketCount());
            smsGatewaySgip.setSpeed(sgipProtocol.getSpeed());
            smsGatewaySgip.setEgressIp(sgipProtocol.getEgressIp());
            smsGatewaySgip.setSpIp(sgipProtocol.getSpIp());
            smsGatewaySgip.setSpPort(sgipProtocol.getSpPort());
            smsGatewaySgipService.save(smsGatewaySgip);
        } else if (ProtocolTypeEnum.smgp.getValue().equals(protocolType)) {
            SmsGatewaySmgpAddDTO smgpProtocol = smsGatewayAddDTO.getSmgpProtocol();
            SmsGatewaySmgp smsGatewaySmgp = new SmsGatewaySmgp();

            smsGatewaySmgp.setSupplierId(supplierId);
            smsGatewaySmgp.setGateway(gateway);
            smsGatewaySmgp.setAccessIp(smgpProtocol.getAccessIp());
            smsGatewaySmgp.setAccessPort(smgpProtocol.getAccessPort());
            smsGatewaySmgp.setClientId(smgpProtocol.getClientId());
            smsGatewaySmgp.setSharedSecret(smgpProtocol.getSharedSecret());
            smsGatewaySmgp.setServiceId(smgpProtocol.getServiceId());
            smsGatewaySmgp.setSpNumber(smgpProtocol.getSpNumber());
            smsGatewaySmgp.setSocketCount(smgpProtocol.getSocketCount());
            smsGatewaySmgp.setSpeed(smgpProtocol.getSpeed());
            smsGatewaySmgpService.save(smsGatewaySmgp);
        } else if (ProtocolTypeEnum.http.getValue().equals(protocolType)) {
            SmsGatewayHttpAddDTO httpProtocol = smsGatewayAddDTO.getHttpProtocol();
            SmsGatewayHttp smsGatewayHttp = new SmsGatewayHttp();

            smsGatewayHttp.setSupplierId(supplierId);
            smsGatewayHttp.setGateway(gateway);
            smsGatewayHttp.setAccessUrl(httpProtocol.getAccessUrl());
            smsGatewayHttp.setUserName(httpProtocol.getUserName());
            smsGatewayHttp.setPassword(httpProtocol.getPassword());
            smsGatewayHttpService.save(smsGatewayHttp);
        } else {
            throw new MyException("不支持的协议类型：" + protocolType);
        }

        // 基本信息
        SmsGateway smsGateway = new SmsGateway();
        smsGateway.setSupplierId(supplierId);
        smsGateway.setGateway(gateway);
        smsGateway.setGatewayName(smsGatewayAddDTO.getGatewayName());
        smsGateway.setProductCode(smsGatewayAddDTO.getProductCode());
        smsGateway.setBusinessType(smsGatewayAddDTO.getBusinessType());
        smsGateway.setProtocolType(smsGatewayAddDTO.getProtocolType());
        smsGateway.setStatus(0);
        smsGateway.setRemark(smsGatewayAddDTO.getRemark());
        save(smsGateway);

        List<String> checkIps = smsGatewayAddDTO.getCheckIps();
        //绑定ip
        if (!ArrayUtil.isEmpty(checkIps)) {
            for (String ip : checkIps) {
                if (!IpUtil.isValidIpv4(ip)) {
                    throw new MyException("ip格式错误：" + ip);
                }
                SmsGatewayCheckIpAddDTO smsGatewayCheckIpAddDTO = new SmsGatewayCheckIpAddDTO();
                smsGatewayCheckIpAddDTO.setGateway(gateway);
                smsGatewayCheckIpAddDTO.setSupplierId(supplierId);
                smsGatewayCheckIpAddDTO.setIp(ip);
                smsGatewayCheckIpService.addSmsGatewayCheckIp(smsGatewayCheckIpAddDTO);

            }
        }

        // 运营商
        SmsGatewayOperator smsGatewayOperator = new SmsGatewayOperator();
        smsGatewayOperator.setSupplierId(supplierId);
        smsGatewayOperator.setGateway(gateway);
        smsGatewayOperator.setStatusCm(0);
        smsGatewayOperator.setStatusCu(0);
        smsGatewayOperator.setStatusCt(0);
        smsGatewayOperatorService.save(smsGatewayOperator);

        // 配置
        SmsGatewayConfig smsGatewayConfig = new SmsGatewayConfig();
        smsGatewayConfig.setGateway(gateway);
        smsGatewayConfig.setSupplierId(supplierId);
        smsGatewayConfigService.save(smsGatewayConfig);

    }

    @Override
    public void updateGateway(SmsGatewayUpdateDTO smsGatewayUpdateDTO) {
        if (null == smsGatewayUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        smsGatewayUpdateDTO.validate();

        String gateway = smsGatewayUpdateDTO.getGateway();

        SmsGateway smsGateway = getById(gateway);
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }

        smsGateway.setGatewayName(smsGatewayUpdateDTO.getGatewayName());
        smsGateway.setBusinessType(smsGatewayUpdateDTO.getBusinessType());
        smsGateway.setRemark(smsGatewayUpdateDTO.getRemark());

        updateById(smsGateway);
    }

    @Override
    public void enableGateway(String Gateway) {
        if (StringUtils.isBlank(Gateway)) {
            throw new MyException("参数不能为空");
        }

        SmsGateway smsGateway = getById(Gateway);
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }

        if (1 == smsGateway.getStatus()) {
            smsGateway.setStatus(0);
            updateById(smsGateway);
        }
    }

    @Override
    public void disableGateway(String gateway) {
        if (StringUtils.isBlank(gateway)) {
            throw new MyException("参数不能为空");
        }

        SmsGateway smsGateway = getById(gateway);
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }

        if (0 == smsGateway.getStatus()) {
            smsGateway.setStatus(1);
            updateById(smsGateway);
        }
    }

    public void convertDict(List<SmsGateway> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((SmsGateway smsGateway) -> {
                convertDict(smsGateway);
            });
        }
    }

    public void convertDict(SmsGateway smsGateway) {
        if (null == smsGateway) {
            return;
        }
        smsGateway.setBusinessTypeName(sysDictDataService.selectValueByDictTypeAndDictValue(DictEnum.business_type.getValue(), smsGateway.getBusinessType()));
    }

}
