package com.shumi365.digital.biz.sms.register.service.impl;

import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSignAttachment;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomSignAttachmentMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomSignAttachmentService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 客户签名更多资料管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterCustomSignAttachmentServiceImpl extends BaseServiceImpl<SmsRegisterCustomSignAttachmentMapper, SmsRegisterCustomSignAttachment> implements ISmsRegisterCustomSignAttachmentService {

}
