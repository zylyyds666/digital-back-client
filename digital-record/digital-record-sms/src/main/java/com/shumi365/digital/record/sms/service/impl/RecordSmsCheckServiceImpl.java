package com.shumi365.digital.record.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsCheck;
import com.shumi365.digital.record.sms.domain.query.RecordSmsCheckPageQuery;
import com.shumi365.digital.record.sms.mapper.RecordSmsCheckMapper;
import com.shumi365.digital.record.sms.service.IRecordSmsCheckService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信审核记录管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class RecordSmsCheckServiceImpl extends BaseServiceImpl<RecordSmsCheckMapper, RecordSmsCheck> implements IRecordSmsCheckService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<RecordSmsCheck> listByPage(RecordSmsCheckPageQuery pageQuery) {
        Page<RecordSmsCheck> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public RecordSmsCheck selectById(Long id) {
        return getById(id);
    }
}