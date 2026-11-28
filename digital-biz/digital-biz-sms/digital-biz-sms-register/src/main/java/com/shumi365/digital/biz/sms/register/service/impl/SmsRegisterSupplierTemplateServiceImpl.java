package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierTemplateAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierTemplateUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierTemplate;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterSupplierTemplatePageQuery;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterSupplierTemplateMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterSupplierTemplateService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.CheckStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.core.common.utils.SerialNumberUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 运营商模板管理接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterSupplierTemplateServiceImpl extends BaseServiceImpl<SmsRegisterSupplierTemplateMapper, SmsRegisterSupplierTemplate> implements ISmsRegisterSupplierTemplateService {

    private final RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<SmsRegisterSupplierTemplate> listByPage(SmsRegisterSupplierTemplatePageQuery pageQuery) {
        Page<SmsRegisterSupplierTemplate> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsRegisterSupplierTemplate selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addSmsGatewayTemplate(SmsRegisterSupplierTemplateAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsRegisterSupplierTemplate smsRegisterSupplierTemplate = BeanUtil.toBean(addDTO, SmsRegisterSupplierTemplate.class);
        smsRegisterSupplierTemplate.setTemplateCode(SerialNumberUtil.generateProjectNumber("WGMB"));
        smsRegisterSupplierTemplate.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());

        save(smsRegisterSupplierTemplate);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsGatewayTemplateBatch(List<SmsRegisterSupplierTemplateAddDTO> addList) {
        if (null == addList || addList.isEmpty()) {
            throw new MyException("参数不能为空");
        }

        for (SmsRegisterSupplierTemplateAddDTO addDTO : addList) {
            addSmsGatewayTemplate(addDTO);
        }
    }

    @Override
    public void updateSmsGatewayTemplate(SmsRegisterSupplierTemplateUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsRegisterSupplierTemplate smsRegisterSupplierTemplate = getById(updateDTO.getId());
        if (null == smsRegisterSupplierTemplate) {
            throw new MyException("模板不存在");
        }


        smsRegisterSupplierTemplate.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());
        smsRegisterSupplierTemplate.setCheckBy(null);
        smsRegisterSupplierTemplate.setCheckMessage(null);
        smsRegisterSupplierTemplate.setCheckTime(null);

        updateById(smsRegisterSupplierTemplate);
    }

    @Override
    public void deleteSmsGatewayTemplate(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsRegisterSupplierTemplate SmsRegisterSupplierTemplate = getById(id);
            if (null != SmsRegisterSupplierTemplate) {
                removeById(id);
            }
        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditPassSmsGatewayTemplate(AuditPassDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterSupplierTemplate byId = getById(id);
            if (null == byId) {
                throw new MyException("短信通道模板不存在:{}", id);
            }
            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterSupplierTemplate::getCheckStatus, CheckStatusEnum.PASS.getValue())
                    .set(SmsRegisterSupplierTemplate::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterSupplierTemplate::getCheckTime, nowDate)
                    .set(SmsRegisterSupplierTemplate::getCheckMessage, null)
                    .eq(SmsRegisterSupplierTemplate::getId, id)
                    .update();

        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditRefuseSmsGatewayTemplate(AuditRefuseDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterSupplierTemplate byId = getById(id);
            if (null == byId) {
                throw new MyException("短信通道模板不存在:{}", id);
            }


            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterSupplierTemplate::getCheckStatus, CheckStatusEnum.REFUSE.getValue())
                    .set(SmsRegisterSupplierTemplate::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterSupplierTemplate::getCheckTime, nowDate)
                    .set(SmsRegisterSupplierTemplate::getCheckMessage, auditDTO.getCheckMessage())
                    .eq(SmsRegisterSupplierTemplate::getId, id)
                    .update();

        }
    }
}
