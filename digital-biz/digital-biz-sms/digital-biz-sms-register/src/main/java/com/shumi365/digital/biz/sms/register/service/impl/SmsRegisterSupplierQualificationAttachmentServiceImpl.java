package com.shumi365.digital.biz.sms.register.service.impl;

import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierQualificationAttachment;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterSupplierQualificationAttachmentMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterSupplierQualificationAttachmentService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 供应商实名资质补充文件接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterSupplierQualificationAttachmentServiceImpl extends BaseServiceImpl<SmsRegisterSupplierQualificationAttachmentMapper, SmsRegisterSupplierQualificationAttachment> implements ISmsRegisterSupplierQualificationAttachmentService {

}
