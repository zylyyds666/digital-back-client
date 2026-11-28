package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomSignAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomSignUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSign;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSignAttachment;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomSignPageQuery;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomSignMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomSignAttachmentService;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomSignService;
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
 * 客户签名管理接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterCustomSignServiceImpl extends BaseServiceImpl<SmsRegisterCustomSignMapper, SmsRegisterCustomSign> implements ISmsRegisterCustomSignService {

    private final RedisTemplateHelper redisTemplate;

    private final ISysFileService sysFileService;

    private final ISmsRegisterCustomSignAttachmentService smsRegisterCustomSignAttachmentService;

    private final ISmsAccountService smsAccountService;

    @Override
    public PageVo<SmsRegisterCustomSign> listByPage(SmsRegisterCustomSignPageQuery pageQuery) {
        Page<SmsRegisterCustomSign> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsRegisterCustomSign selectById(Long id) {
        SmsRegisterCustomSign byId = getById(id);
        List<SmsRegisterCustomSignAttachment> list = smsRegisterCustomSignAttachmentService.list(new LambdaQueryWrapper<SmsRegisterCustomSignAttachment>()
                .eq(SmsRegisterCustomSignAttachment::getSmsRegisterCustomerSignId, byId.getId()));
        if (!ArrayUtil.isEmpty(list)) {
            byId.setAdditionalMaterials(list);
        }
        return byId;
    }

    @Override
    public void addSmsAccountSign(SmsRegisterCustomSignAddDTO addDTO) {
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
        SmsRegisterCustomSign smsRegisterCustomSign = BeanUtil.toBean(addDTO, SmsRegisterCustomSign.class);
        smsRegisterCustomSign.setCustomerId(smsAccount.getCustomerId());
        smsRegisterCustomSign.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());

        save(smsRegisterCustomSign);

        List<Long> fileIds = addDTO.getFileId();
        ArrayList<SmsRegisterCustomSignAttachment> attachments = new ArrayList<>();
        for (Long fileId : fileIds) {
            SysFile byId = sysFileService.getById(fileId);
            if (null != byId) {

                SmsRegisterCustomSignAttachment attachment = BeanUtil.copyProperties(byId, SmsRegisterCustomSignAttachment.class, "id");
                attachment.setCustomerId(smsRegisterCustomSign.getCustomerId());
                attachment.setFileId(byId.getId());
                attachment.setSmsRegisterCustomerSignId(smsRegisterCustomSign.getId());
                attachments.add(attachment);
            }
        }
        //批量添加补充材料
        smsRegisterCustomSignAttachmentService.saveBatch(attachments);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsAccountSignBatch(List<SmsRegisterCustomSignAddDTO> addList) {
        if (null == addList || addList.isEmpty()) {
            throw new MyException("参数不能为空");
        }

        for (SmsRegisterCustomSignAddDTO addDTO : addList) {
            addSmsAccountSign(addDTO);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSmsAccountSign(SmsRegisterCustomSignUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        SmsRegisterCustomSign smsRegisterCustomSign = getById(updateDTO.getId());
        if (null == smsRegisterCustomSign) {
            throw new MyException("签名不存在");
        }

        BeanUtil.copyProperties(updateDTO, smsRegisterCustomSign, "id");

        smsRegisterCustomSign.setCheckStatus(CheckStatusEnum.SUBMIT.getValue());
        smsRegisterCustomSign.setCheckBy(null);
        smsRegisterCustomSign.setCheckMessage(null);
        smsRegisterCustomSign.setCheckTime(null);

        updateById(smsRegisterCustomSign);
        //先删除
        smsRegisterCustomSignAttachmentService.remove(new LambdaQueryWrapper<SmsRegisterCustomSignAttachment>()
                .eq(SmsRegisterCustomSignAttachment::getSmsRegisterCustomerSignId, updateDTO.getId()));
        //在添加
        List<Long> fileIds = updateDTO.getFileId();
        ArrayList<SmsRegisterCustomSignAttachment> attachments = new ArrayList<>();
        for (Long fileId : fileIds) {
            SysFile byId = sysFileService.getById(fileId);
            if (null != byId) {

                SmsRegisterCustomSignAttachment attachment = BeanUtil.copyProperties(byId, SmsRegisterCustomSignAttachment.class, "id");
                attachment.setCustomerId(smsRegisterCustomSign.getCustomerId());
                attachment.setFileId(byId.getId());
                attachment.setSmsRegisterCustomerSignId(smsRegisterCustomSign.getId());
                attachments.add(attachment);
            }
        }
        //批量添加补充材料
        smsRegisterCustomSignAttachmentService.saveBatch(attachments);
    }

    @Override
    public void deleteSmsAccountSign(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsRegisterCustomSign smsRegisterCustomSign = getById(id);
            if (null != smsRegisterCustomSign) {
                removeById(id);
            }
        }
    }

    @Override
    public List<SmsRegisterCustomSign> selectSmsRegisterCustomSignList(SmsRegisterCustomSignPageQuery pageQuery) {

        return baseMapper.selectList(pageQuery.toLambdaQueryWrapper());
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditPassSmsAccountSign(AuditPassDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterCustomSign byId = getById(id);
            if (null == byId) {
                throw new MyException("账号签名不存在:{}", id);
            }
            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterCustomSign::getCheckStatus, CheckStatusEnum.PASS.getValue())
                    .set(SmsRegisterCustomSign::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterCustomSign::getCheckTime, nowDate)
                    .set(SmsRegisterCustomSign::getCheckMessage, null)
                    .eq(SmsRegisterCustomSign::getId, id)
                    .update();

        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditRefuseSmsAccountSign(AuditRefuseDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditDTO.validate();
        Long[] ids = auditDTO.getIds();

        for (Long id : ids) {
            SmsRegisterCustomSign byId = getById(id);
            if (null == byId) {
                throw new MyException("账号签名不存在:{}", id);
            }


            Date nowDate = new Date();
            lambdaUpdate()
                    .set(SmsRegisterCustomSign::getCheckStatus, CheckStatusEnum.REFUSE.getValue())
                    .set(SmsRegisterCustomSign::getCheckBy, auditDTO.getCheckBy())
                    .set(SmsRegisterCustomSign::getCheckTime, nowDate)
                    .set(SmsRegisterCustomSign::getCheckMessage, auditDTO.getCheckMessage())
                    .eq(SmsRegisterCustomSign::getId, id)
                    .update();

        }
    }
}
