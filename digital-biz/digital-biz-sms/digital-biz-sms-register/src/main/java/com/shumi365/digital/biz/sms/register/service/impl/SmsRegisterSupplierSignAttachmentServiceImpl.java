package com.shumi365.digital.biz.sms.register.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierSign;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierSignAttachment;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterSupplierSignAttachmentMapper;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterSupplierSignMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterSupplierSignAttachmentService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 供应商签名更多资料管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterSupplierSignAttachmentServiceImpl extends BaseServiceImpl<SmsRegisterSupplierSignAttachmentMapper, SmsRegisterSupplierSignAttachment> implements ISmsRegisterSupplierSignAttachmentService {

}
