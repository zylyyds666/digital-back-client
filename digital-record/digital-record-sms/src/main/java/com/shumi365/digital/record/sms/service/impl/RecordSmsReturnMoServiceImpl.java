package com.shumi365.digital.record.sms.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsReturnMo;
import com.shumi365.digital.record.sms.domain.query.RecordSmsReturnMoPageQuery;
import com.shumi365.digital.record.sms.mapper.RecordSmsReturnMoMapper;
import com.shumi365.digital.record.sms.service.IRecordSmsReturnMoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信返回上行记录管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class RecordSmsReturnMoServiceImpl extends BaseServiceImpl<RecordSmsReturnMoMapper, RecordSmsReturnMo> implements IRecordSmsReturnMoService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<RecordSmsReturnMo> listByPage(RecordSmsReturnMoPageQuery pageQuery) {
        Page<RecordSmsReturnMo> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public RecordSmsReturnMo selectById(Long id) {
        return getById(id);
    }
}