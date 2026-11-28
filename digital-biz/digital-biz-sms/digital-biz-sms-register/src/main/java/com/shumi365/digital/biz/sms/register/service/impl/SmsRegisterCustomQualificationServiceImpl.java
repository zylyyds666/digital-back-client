package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomQualificationAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomQualificationUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualification;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualificationAttachment;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomQualificationPageQuery;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomQualificationQuery;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomQualificationMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomQualificationAttachmentService;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomQualificationService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.CheckStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.service.ISysFileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 客户资质管理接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterCustomQualificationServiceImpl extends BaseServiceImpl<SmsRegisterCustomQualificationMapper, SmsRegisterCustomQualification> implements ISmsRegisterCustomQualificationService {

    private final ISysFileService sysFileService;

    private final ISmsRegisterCustomQualificationAttachmentService smsRegisterCustomQualificationAttachmentService;

    @Override
    public PageVo<SmsRegisterCustomQualification> listByPage(SmsRegisterCustomQualificationPageQuery pageQuery) {
        Page<SmsRegisterCustomQualification> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsRegisterCustomQualification selectById(Long id) {
        SmsRegisterCustomQualification byId = getById(id);
        List<SmsRegisterCustomQualificationAttachment> list = smsRegisterCustomQualificationAttachmentService.list(new LambdaQueryWrapper<SmsRegisterCustomQualificationAttachment>()
                .eq(SmsRegisterCustomQualificationAttachment::getRegisterCustomerQualificationId, id));
        if (!ArrayUtil.isEmpty(list)) {
            byId.setAdditionalMaterials(list);
        }
        return getById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsAccountQualification(SmsRegisterCustomQualificationAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();


        SmsRegisterCustomQualification registerCustomQualification = BeanUtil.toBean(addDTO, SmsRegisterCustomQualification.class);
        registerCustomQualification.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());

        save(registerCustomQualification);

        List<Long> fileIds = addDTO.getFileId();
        ArrayList<SmsRegisterCustomQualificationAttachment> attachments = new ArrayList<>();
        for (Long fileId : fileIds) {
            SysFile byId = sysFileService.getById(fileId);
            if (null != byId) {

                SmsRegisterCustomQualificationAttachment qualificationAttachment = BeanUtil.copyProperties(byId, SmsRegisterCustomQualificationAttachment.class, "id");
                qualificationAttachment.setCustomerId(addDTO.getCustomerId());
                qualificationAttachment.setFileId(byId.getId());
                qualificationAttachment.setRegisterCustomerQualificationId(registerCustomQualification.getId());
                attachments.add(qualificationAttachment);
            }
        }
        //批量添加补充材料
        smsRegisterCustomQualificationAttachmentService.saveBatch(attachments);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsAccountQualificationBatch(List<SmsRegisterCustomQualificationAddDTO> addList) {
        if (null == addList || addList.isEmpty()) {
            throw new MyException("参数不能为空");
        }

        for (SmsRegisterCustomQualificationAddDTO addDTO : addList) {
            addSmsAccountQualification(addDTO);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSmsAccountQualification(SmsRegisterCustomQualificationUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsRegisterCustomQualification registerCustomQualification = getById(updateDTO.getId());
        if (null == registerCustomQualification) {
            throw new MyException("资质不存在");
        }

        BeanUtil.copyProperties(updateDTO, registerCustomQualification, "id");

        registerCustomQualification.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());
        registerCustomQualification.setCheckBy(null);
        registerCustomQualification.setCheckMessage(null);
        registerCustomQualification.setCheckTime(null);

        updateById(registerCustomQualification);

        //先删除上传的补充材料
        smsRegisterCustomQualificationAttachmentService.remove(new LambdaQueryWrapper<SmsRegisterCustomQualificationAttachment>()
                .eq(SmsRegisterCustomQualificationAttachment::getRegisterCustomerQualificationId, registerCustomQualification.getId())
        );
        List<Long> fileIds = updateDTO.getFileId();
        ArrayList<SmsRegisterCustomQualificationAttachment> attachments = new ArrayList<>();
        for (Long fileId : fileIds) {
            SysFile byId = sysFileService.getById(fileId);
            if (null != byId) {

                SmsRegisterCustomQualificationAttachment qualificationAttachment = BeanUtil.copyProperties(byId, SmsRegisterCustomQualificationAttachment.class, "id");
                qualificationAttachment.setCustomerId(registerCustomQualification.getCustomerId());
                qualificationAttachment.setFileId(byId.getId());
                qualificationAttachment.setRegisterCustomerQualificationId(registerCustomQualification.getId());
                attachments.add(qualificationAttachment);
            }
        }
        //批量添加补充材料
        smsRegisterCustomQualificationAttachmentService.saveBatch(attachments);
    }

    @Override
    public void deleteSmsAccountQualification(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsRegisterCustomQualification registerCustomQualification = getById(id);
            if (null != registerCustomQualification) {
                removeById(id);
            }
        }
    }

    @Override
    public List<SmsRegisterCustomQualification> selectSmsRegisterCustomQualification(SmsRegisterCustomQualificationQuery query) {

        return list(query.toLambdaQueryWrapper());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditPassQualification(AuditPassDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterCustomQualification byId = getById(id);
            if (null == byId) {
                throw new MyException("账号资质不存在:{}", id);
            }
            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterCustomQualification::getCheckStatus, CheckStatusEnum.PASS.getValue())
                    .set(SmsRegisterCustomQualification::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterCustomQualification::getCheckTime, nowDate)
                    .set(SmsRegisterCustomQualification::getCheckMessage, null)
                    .eq(SmsRegisterCustomQualification::getId, id)
                    .update();

        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditRefuseQualification(AuditRefuseDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterCustomQualification byId = getById(id);
            if (null == byId) {
                throw new MyException("账号资质不存在:{}", id);
            }


            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterCustomQualification::getCheckStatus, CheckStatusEnum.REFUSE.getValue())
                    .set(SmsRegisterCustomQualification::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterCustomQualification::getCheckTime, nowDate)
                    .set(SmsRegisterCustomQualification::getCheckMessage, auditDTO.getCheckMessage())
                    .eq(SmsRegisterCustomQualification::getId, id)
                    .update();

        }
    }
}
