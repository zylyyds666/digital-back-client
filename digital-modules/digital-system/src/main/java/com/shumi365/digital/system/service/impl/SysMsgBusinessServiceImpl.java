package com.shumi365.digital.system.service.impl;

import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.system.domain.entity.SysMsgBusiness;
import com.shumi365.digital.system.mapper.SysMsgBusinessMapper;
import com.shumi365.digital.system.service.ISysMsgBusinessService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 消息业务接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysMsgBusinessServiceImpl extends BaseServiceImpl<SysMsgBusinessMapper, SysMsgBusiness> implements ISysMsgBusinessService {

}