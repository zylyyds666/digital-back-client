package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierSignAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierSignUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.*;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterSupplierSignPageQuery;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterSupplierSignMapper;
import com.shumi365.digital.biz.sms.register.service.*;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.CheckStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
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
 * 运营商签名管理接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterSupplierSignServiceImpl extends BaseServiceImpl<SmsRegisterSupplierSignMapper, SmsRegisterSupplierSign> implements ISmsRegisterSupplierSignService {

    private final RedisTemplateHelper redisTemplate;

    private final ISmsRegisterCustomSignService smsRegisterCustomSignService;

    private final ISmsRegisterSupplierSignAttachmentService smsRegisterSupplierSignAttachmentService;

    private final ISmsRegisterCustomQualificationService smsRegisterCustomQualificationService;

    private final ISmsRegisterCustomQualificationAttachmentService smsRegisterCustomQualificationAttachmentService;

    private final ISmsRegisterSupplierQualificationService smsRegisterSupplierQualificationService;

    private final ISmsRegisterSupplierQualificationAttachmentService smsRegisterSupplierQualificationAttachmentService;

    private final ISysFileService sysFileService;

    @Override
    public PageVo<SmsRegisterSupplierSign> listByPage(SmsRegisterSupplierSignPageQuery pageQuery) {
        Page<SmsRegisterSupplierSign> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        List<SmsRegisterSupplierSign> records = page.getRecords();
        if (!ArrayUtil.isEmpty(records)) {
            for (SmsRegisterSupplierSign record : records) {
                List<SmsRegisterSupplierSignAttachment> attachments = smsRegisterSupplierSignAttachmentService.list(new LambdaQueryWrapper<SmsRegisterSupplierSignAttachment>().eq(SmsRegisterSupplierSignAttachment::getSmsRegisterSupplierSignId, record.getId()));
                if (!ArrayUtil.isEmpty(attachments)) {
                    record.setAdditionalMaterials(attachments);
                }
            }
        }

        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public SmsRegisterSupplierSign selectById(Long id) {
        SmsRegisterSupplierSign byId = getById(id);
        List<SmsRegisterSupplierSignAttachment> list = smsRegisterSupplierSignAttachmentService.list(new LambdaQueryWrapper<SmsRegisterSupplierSignAttachment>().eq(SmsRegisterSupplierSignAttachment::getSmsRegisterSupplierSignId, byId.getId()));
        if (!ArrayUtil.isEmpty(list)) {
            byId.setAdditionalMaterials(list);
        }
        return byId;
    }

    @Override
    public void addSmsGatewaySign(SmsRegisterSupplierSignAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        // 根据signId获取SmsRegisterCustomSign信息
        Long signId = addDTO.getSignId();

        if (ObjUtil.isNotNull(addDTO.getSignId())) {
            SmsRegisterCustomSign smsRegisterCustomSign = smsRegisterCustomSignService.selectById(signId);
            if (null == smsRegisterCustomSign) {
                throw new MyException("签名信息不存在：{}", signId);
            }

            SmsRegisterSupplierSign smsRegisterSupplierSign = BeanUtil.toBean(addDTO, SmsRegisterSupplierSign.class);
            // 从CustomSign复制签名相关信息
            BeanUtil.copyProperties(smsRegisterCustomSign, smsRegisterSupplierSign, "id", "customerId", "createTime", "updateTime", "createBy", "updateBy");
            smsRegisterSupplierSign.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());

            Long qualificationId = smsRegisterCustomSign.getQualificationId();

            save(smsRegisterSupplierSign);

            // 复制签名附件additionalMaterials
            List<SmsRegisterCustomSignAttachment> customAttachments = smsRegisterCustomSign.getAdditionalMaterials();
            if (!ArrayUtil.isEmpty(customAttachments)) {
                ArrayList<SmsRegisterSupplierSignAttachment> supplierAttachments = new ArrayList<>();
                for (SmsRegisterCustomSignAttachment customAttachment : customAttachments) {
                    SmsRegisterSupplierSignAttachment supplierAttachment = BeanUtil.copyProperties(customAttachment, SmsRegisterSupplierSignAttachment.class, "id", "customerId", "smsRegisterCustomerSignId");
                    supplierAttachment.setSmsRegisterSupplierSignId(smsRegisterSupplierSign.getId());
                    supplierAttachments.add(supplierAttachment);
                }
                smsRegisterSupplierSignAttachmentService.saveBatch(supplierAttachments);
            }

            // 根据qualificationId查询资质信息并保存到供应商资质表
            if (null != qualificationId) {
                SmsRegisterCustomQualification smsRegisterCustomQualification = smsRegisterCustomQualificationService.selectById(qualificationId);
                if (null != smsRegisterCustomQualification) {
                    SmsRegisterSupplierQualification smsRegisterSupplierQualification = new SmsRegisterSupplierQualification();
                    BeanUtil.copyProperties(smsRegisterCustomQualification, smsRegisterSupplierQualification, "id", "createTime", "updateTime", "createBy", "updateBy");

                    smsRegisterSupplierQualificationService.save(smsRegisterSupplierQualification);

                    // 复制资质附件
                    List<SmsRegisterCustomQualificationAttachment> customQualAttachments = smsRegisterCustomQualification.getAdditionalMaterials();
                    if (!ArrayUtil.isEmpty(customQualAttachments)) {
                        ArrayList<SmsRegisterSupplierQualificationAttachment> supplierQualAttachments = new ArrayList<>();
                        for (SmsRegisterCustomQualificationAttachment customQualAttachment : customQualAttachments) {
                            SmsRegisterSupplierQualificationAttachment supplierQualAttachment = BeanUtil.copyProperties(customQualAttachment, SmsRegisterSupplierQualificationAttachment.class, "id", "customerId", "registerCustomerQualificationId");
                            supplierQualAttachment.setRegisterSupplierQualificationId(smsRegisterSupplierQualification.getId());
                            supplierQualAttachments.add(supplierQualAttachment);
                        }
                        smsRegisterSupplierQualificationAttachmentService.saveBatch(supplierQualAttachments);
                    }

                    // 将供应商资质ID回写到签名记录
                    smsRegisterSupplierSign.setQualificationId(smsRegisterSupplierQualification.getId());
                    updateById(smsRegisterSupplierSign);
                }
            }
        } else {
            SmsRegisterSupplierSign smsRegisterSupplierSign = BeanUtil.copyProperties(addDTO, SmsRegisterSupplierSign.class, "id", "customerId", "createTime", "updateTime", "createBy", "updateBy");
            smsRegisterSupplierSign.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());

            save(smsRegisterSupplierSign);
            List<Long> fileIds = addDTO.getFileId();
            ArrayList<SmsRegisterSupplierSignAttachment> attachments = new ArrayList<>();
            for (Long fileId : fileIds) {
                SysFile byId = sysFileService.getById(fileId);
                if (null != byId) {

                    SmsRegisterSupplierSignAttachment attachment = BeanUtil.copyProperties(byId, SmsRegisterSupplierSignAttachment.class, "id");
                    attachment.setFileId(byId.getId());
                    attachment.setSmsRegisterSupplierSignId(smsRegisterSupplierSign.getId());
                    attachments.add(attachment);
                }
            }
            //批量添加补充材料
            smsRegisterSupplierSignAttachmentService.saveBatch(attachments);
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsGatewaySignBatch(List<SmsRegisterSupplierSignAddDTO> addList) {
        if (null == addList || addList.isEmpty()) {
            throw new MyException("参数不能为空");
        }

        for (SmsRegisterSupplierSignAddDTO addDTO : addList) {
            addSmsGatewaySign(addDTO);
        }
    }

    @Override
    public void updateSmsGatewaySign(SmsRegisterSupplierSignUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsRegisterSupplierSign smsRegisterSupplierSign = getById(updateDTO.getId());
        if (null == smsRegisterSupplierSign) {
            throw new MyException("签名不存在");
        }



        BeanUtil.copyProperties(updateDTO, smsRegisterSupplierSign, "id", "customerId", "createTime", "updateTime", "createBy", "updateBy");
        // 覆盖DTO中用户可修改的字段
        BeanUtil.copyProperties(updateDTO, smsRegisterSupplierSign, "id");

        smsRegisterSupplierSign.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());
        smsRegisterSupplierSign.setCheckBy(null);
        smsRegisterSupplierSign.setCheckMessage(null);
        smsRegisterSupplierSign.setCheckTime(null);

        updateById(smsRegisterSupplierSign);

        // 先删除旧附件
        smsRegisterSupplierSignAttachmentService.remove(new LambdaQueryWrapper<SmsRegisterSupplierSignAttachment>().eq(SmsRegisterSupplierSignAttachment::getSmsRegisterSupplierSignId, updateDTO.getId()));
        List<Long> fileIds = updateDTO.getFileId();
        ArrayList<SmsRegisterSupplierSignAttachment> attachments = new ArrayList<>();
        for (Long fileId : fileIds) {
            SysFile byId = sysFileService.getById(fileId);
            if (null != byId) {

                SmsRegisterSupplierSignAttachment attachment = BeanUtil.copyProperties(byId, SmsRegisterSupplierSignAttachment.class, "id");
                attachment.setFileId(byId.getId());
                attachment.setSmsRegisterSupplierSignId(smsRegisterSupplierSign.getId());
                attachments.add(attachment);
            }
        }
        //批量添加补充材料
        smsRegisterSupplierSignAttachmentService.saveBatch(attachments);
    }

    @Override
    public void deleteSmsGatewaySign(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsRegisterSupplierSign smsRegisterSupplierSign = getById(id);
            if (null != smsRegisterSupplierSign) {
                removeById(id);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditPassSmsGatewaySign(AuditPassDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterSupplierSign byId = getById(id);
            if (null == byId) {
                throw new MyException("短信通道签名不存在:{}", id);
            }
            Date nowDate = new Date();
            lambdaUpdate().set(SmsRegisterSupplierSign::getCheckStatus, CheckStatusEnum.PASS.getValue()).set(SmsRegisterSupplierSign::getCheckBy, auditDTO.getCheckBy()).set(SmsRegisterSupplierSign::getCheckTime, nowDate).set(SmsRegisterSupplierSign::getCheckMessage, null).eq(SmsRegisterSupplierSign::getId, id).update();

        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditRefuseSmsGatewaySign(AuditRefuseDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterSupplierSign byId = getById(id);
            if (null == byId) {
                throw new MyException("短信通道签名不存在:{}", id);
            }


            Date nowDate = new Date();
            lambdaUpdate().set(SmsRegisterSupplierSign::getCheckStatus, CheckStatusEnum.REFUSE.getValue()).set(SmsRegisterSupplierSign::getCheckBy, auditDTO.getCheckBy()).set(SmsRegisterSupplierSign::getCheckTime, nowDate).set(SmsRegisterSupplierSign::getCheckMessage, auditDTO.getCheckMessage()).eq(SmsRegisterSupplierSign::getId, id).update();

        }
    }
}
