package com.shumi365.digital.biz.sms.register.service.impl;

import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualification;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualificationAttachment;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomQualificationAttachmentMapper;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomQualificationMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomQualificationAttachmentService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 客户实名资质补充文件接口实现
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterCustomQualificationAttachmentServiceImpl extends BaseServiceImpl<SmsRegisterCustomQualificationAttachmentMapper, SmsRegisterCustomQualificationAttachment> implements ISmsRegisterCustomQualificationAttachmentService {

}
