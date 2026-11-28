package com.shumi365.digital.record.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsReturnStatus;
import com.shumi365.digital.record.sms.domain.query.RecordSmsReturnStatusPageQuery;
import com.shumi365.digital.record.sms.mapper.RecordSmsReturnStatusMapper;
import com.shumi365.digital.record.sms.service.IRecordSmsReturnStatusService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信返回状态记录管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class RecordSmsReturnStatusServiceImpl extends BaseServiceImpl<RecordSmsReturnStatusMapper, RecordSmsReturnStatus> implements IRecordSmsReturnStatusService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<RecordSmsReturnStatus> listByPage(RecordSmsReturnStatusPageQuery pageQuery) {
        Page<RecordSmsReturnStatus> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public RecordSmsReturnStatus selectById(Long id) {
        return getById(id);
    }
}