package com.shumi365.digital.record.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsSubmit;
import com.shumi365.digital.record.sms.domain.query.RecordSmsSubmitPageQuery;
import com.shumi365.digital.record.sms.mapper.RecordSmsSubmitMapper;
import com.shumi365.digital.record.sms.service.IRecordSmsSubmitService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信提交记录管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class RecordSmsSubmitServiceImpl extends BaseServiceImpl<RecordSmsSubmitMapper, RecordSmsSubmit> implements IRecordSmsSubmitService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<RecordSmsSubmit> listByPage(RecordSmsSubmitPageQuery pageQuery) {
        Page<RecordSmsSubmit> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public RecordSmsSubmit selectById(Long id) {
        return getById(id);
    }
}