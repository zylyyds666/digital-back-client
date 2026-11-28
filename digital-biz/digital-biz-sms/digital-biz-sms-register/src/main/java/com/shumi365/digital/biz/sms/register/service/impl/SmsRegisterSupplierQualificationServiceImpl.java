package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierQualificationAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierQualificationUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierQualification;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierQualificationAttachment;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterSupplierQualificationPageQuery;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterSupplierQualificationMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterSupplierQualificationAttachmentService;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterSupplierQualificationService;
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
 * 供应商实名资质管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterSupplierQualificationServiceImpl extends BaseServiceImpl<SmsRegisterSupplierQualificationMapper, SmsRegisterSupplierQualification> implements ISmsRegisterSupplierQualificationService {

    private final ISysFileService sysFileService;

    private final ISmsRegisterSupplierQualificationAttachmentService smsRegisterSupplierQualificationAttachmentService;


    @Override
    public PageVo<SmsRegisterSupplierQualification> listByPage(SmsRegisterSupplierQualificationPageQuery pageQuery) {
        Page<SmsRegisterSupplierQualification> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsRegisterSupplierQualification selectById(Long id) {
        SmsRegisterSupplierQualification byId = getById(id);
        List<SmsRegisterSupplierQualificationAttachment> list = smsRegisterSupplierQualificationAttachmentService.list(new LambdaQueryWrapper<SmsRegisterSupplierQualificationAttachment>()
                .eq(SmsRegisterSupplierQualificationAttachment::getRegisterSupplierQualificationId, id));
        if (!ArrayUtil.isEmpty(list)) {
            byId.setAdditionalMaterials(list);
        }
        return byId;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsGatewayQualification(SmsRegisterSupplierQualificationAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsRegisterSupplierQualification registerSupplierQualification = BeanUtil.toBean(addDTO, SmsRegisterSupplierQualification.class);
        registerSupplierQualification.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());

        save(registerSupplierQualification);

        List<Long> fileIds = addDTO.getFileId();
        ArrayList<SmsRegisterSupplierQualificationAttachment> attachments = new ArrayList<>();
        for (Long fileId : fileIds) {
            SysFile byId = sysFileService.getById(fileId);
            if (null != byId) {

                SmsRegisterSupplierQualificationAttachment qualificationAttachment = BeanUtil.copyProperties(byId, SmsRegisterSupplierQualificationAttachment.class, "id");
                qualificationAttachment.setFileId(byId.getId());
                qualificationAttachment.setRegisterSupplierQualificationId(registerSupplierQualification.getId());
                attachments.add(qualificationAttachment);
            }
        }
        //批量添加补充材料
        smsRegisterSupplierQualificationAttachmentService.saveBatch(attachments);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSmsGatewayQualification(SmsRegisterSupplierQualificationUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsRegisterSupplierQualification registerSupplierQualification = getById(updateDTO.getId());
        if (null == registerSupplierQualification) {
            throw new MyException("资质不存在");
        }

        BeanUtil.copyProperties(updateDTO, registerSupplierQualification, "id");

        registerSupplierQualification.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());
        registerSupplierQualification.setCheckBy(null);
        registerSupplierQualification.setCheckMessage(null);
        registerSupplierQualification.setCheckTime(null);

        updateById(registerSupplierQualification);

        //先删除上传的补充材料
        smsRegisterSupplierQualificationAttachmentService.remove(new LambdaQueryWrapper<SmsRegisterSupplierQualificationAttachment>()
                .eq(SmsRegisterSupplierQualificationAttachment::getRegisterSupplierQualificationId, registerSupplierQualification.getId())
        );
        List<Long> fileIds = updateDTO.getFileId();
        ArrayList<SmsRegisterSupplierQualificationAttachment> attachments = new ArrayList<>();
        for (Long fileId : fileIds) {
            SysFile byId = sysFileService.getById(fileId);
            if (null != byId) {

                SmsRegisterSupplierQualificationAttachment qualificationAttachment = BeanUtil.copyProperties(byId, SmsRegisterSupplierQualificationAttachment.class, "id");
                qualificationAttachment.setFileId(byId.getId());
                qualificationAttachment.setRegisterSupplierQualificationId(registerSupplierQualification.getId());
                attachments.add(qualificationAttachment);
            }
        }
        //批量添加补充材料
        smsRegisterSupplierQualificationAttachmentService.saveBatch(attachments);
    }

    @Override
    public void deleteSmsGatewayQualification(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsRegisterSupplierQualification registerSupplierQualification = getById(id);
            if (null != registerSupplierQualification) {
                removeById(id);
            }
        }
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
            SmsRegisterSupplierQualification byId = getById(id);
            if (null == byId) {
                throw new MyException("通道资质不存在:{}", id);
            }
            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterSupplierQualification::getCheckStatus, CheckStatusEnum.PASS.getValue())
                    .set(SmsRegisterSupplierQualification::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterSupplierQualification::getCheckTime, nowDate)
                    .set(SmsRegisterSupplierQualification::getCheckMessage, null)
                    .eq(SmsRegisterSupplierQualification::getId, id)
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
            SmsRegisterSupplierQualification byId = getById(id);
            if (null == byId) {
                throw new MyException("通道资质不存在:{}", id);
            }


            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterSupplierQualification::getCheckStatus, CheckStatusEnum.REFUSE.getValue())
                    .set(SmsRegisterSupplierQualification::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterSupplierQualification::getCheckTime, nowDate)
                    .set(SmsRegisterSupplierQualification::getCheckMessage, auditDTO.getCheckMessage())
                    .eq(SmsRegisterSupplierQualification::getId, id)
                    .update();

        }
    }
}
