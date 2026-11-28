package com.shumi365.digital.quartz.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.quartz.domain.query.QuartzJobPageQuery;
import com.shumi365.digital.quartz.entity.QuartzJob;
import com.shumi365.digital.quartz.mapper.QuartzJobMapper;
import com.shumi365.digital.quartz.service.IQuartzJobService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 定时任务接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class QuartzJobServiceImpl extends BaseServiceImpl<QuartzJobMapper, QuartzJob> implements IQuartzJobService {

    @Override
    public PageVo<QuartzJob> listByPage(QuartzJobPageQuery pageQuery) {
        Page<QuartzJob> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }


    @Override
    public List<QuartzJob> findByJobClassName(String jobClassName) {
       return list(new LambdaQueryWrapper<QuartzJob>().eq(QuartzJob::getJobClassName, jobClassName).orderByDesc(QuartzJob::getCreateTime));
    }
}