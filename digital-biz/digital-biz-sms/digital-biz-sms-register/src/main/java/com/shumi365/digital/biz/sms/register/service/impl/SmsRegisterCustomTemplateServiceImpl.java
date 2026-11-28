package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomTemplateAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomTemplateUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomTemplate;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomTemplatePageQuery;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomTemplateMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomTemplateService;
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
 * 客户模板管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterCustomTemplateServiceImpl extends BaseServiceImpl<SmsRegisterCustomTemplateMapper, SmsRegisterCustomTemplate> implements ISmsRegisterCustomTemplateService {

    private final RedisTemplateHelper redisTemplate;

    private final ISmsAccountService smsAccountService;

    @Override
    public PageVo<SmsRegisterCustomTemplate> listByPage(SmsRegisterCustomTemplatePageQuery pageQuery) {
        Page<SmsRegisterCustomTemplate> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsRegisterCustomTemplate selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addSmsAccountTemplate(SmsRegisterCustomTemplateAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();
        String account = addDTO.getAccount();
        SmsAccount smsAccount = smsAccountService.selectByAccount(account);
        if (null == smsAccount) {
            throw new MyException("客户账号不存在：{}", account);
        }

        SmsRegisterCustomTemplate smsRegisterCustomTemplate = BeanUtil.toBean(addDTO, SmsRegisterCustomTemplate.class);
        smsRegisterCustomTemplate.setTemplateCode(SerialNumberUtil.generateProjectNumber("MB"));
        smsRegisterCustomTemplate.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());
        smsRegisterCustomTemplate.setCustomerId(smsAccount.getCustomerId());
        save(smsRegisterCustomTemplate);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsAccountTemplateBatch(List<SmsRegisterCustomTemplateAddDTO> addList) {
        if (null == addList || addList.isEmpty()) {
            throw new MyException("参数不能为空");
        }

        for (SmsRegisterCustomTemplateAddDTO addDTO : addList) {
            addSmsAccountTemplate(addDTO);
        }
    }

    @Override
    public void updateSmsAccountTemplate(SmsRegisterCustomTemplateUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsRegisterCustomTemplate smsRegisterCustomTemplate = getById(updateDTO.getId());
        if (null == smsRegisterCustomTemplate) {
            throw new MyException("模板不存在");
        }

        BeanUtil.copyProperties(updateDTO, smsRegisterCustomTemplate, "id");

        smsRegisterCustomTemplate.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());
        smsRegisterCustomTemplate.setCheckBy(null);
        smsRegisterCustomTemplate.setCheckMessage(null);
        smsRegisterCustomTemplate.setCheckTime(null);

        updateById(smsRegisterCustomTemplate);
    }

    @Override
    public void deleteSmsAccountTemplate(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsRegisterCustomTemplate smsRegisterCustomTemplate = getById(id);
            if (null != smsRegisterCustomTemplate) {
                removeById(id);
            }
        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditPassSmsCustomTemplate(AuditPassDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterCustomTemplate byId = getById(id);
            if (null == byId) {
                throw new MyException("短信账号模板不存在:{}", id);
            }
            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterCustomTemplate::getCheckStatus, CheckStatusEnum.PASS.getValue())
                    .set(SmsRegisterCustomTemplate::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterCustomTemplate::getCheckTime, nowDate)
                    .set(SmsRegisterCustomTemplate::getCheckMessage, null)
                    .eq(SmsRegisterCustomTemplate::getId, id)
                    .update();

        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditRefuseSmsCustomTemplate(AuditRefuseDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterCustomTemplate byId = getById(id);
            if (null == byId) {
                throw new MyException("短信账号模板不存在:{}", id);
            }


            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterCustomTemplate::getCheckStatus, CheckStatusEnum.REFUSE.getValue())
                    .set(SmsRegisterCustomTemplate::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterCustomTemplate::getCheckTime, nowDate)
                    .set(SmsRegisterCustomTemplate::getCheckMessage, auditDTO.getCheckMessage())
                    .eq(SmsRegisterCustomTemplate::getId, id)
                    .update();

        }
    }
}
