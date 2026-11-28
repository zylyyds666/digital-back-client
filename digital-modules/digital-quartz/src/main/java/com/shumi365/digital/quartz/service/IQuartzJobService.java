package com.shumi365.digital.quartz.service;


import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.quartz.domain.query.QuartzJobPageQuery;
import com.shumi365.digital.quartz.entity.QuartzJob;

import java.util.List;

/**
 * 定时任务接口
 * @author qun
 */
public interface IQuartzJobService extends BaseService<QuartzJob> {

    /**
     * 分页查询
     *
     * @param pageQuery
     * @return
     */
    PageVo<QuartzJob> listByPage(QuartzJobPageQuery pageQuery);

    /**
     * 通过类名获取
     * @param jobClassName
     * @return
     */
    List<QuartzJob> findByJobClassName(String jobClassName);
}