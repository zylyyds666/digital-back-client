package com.shumi365.digital.system.service;


import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.entity.SysLogOperate;
import com.shumi365.digital.system.domain.query.SysLogOperatePageQuery;
import com.shumi365.digital.system.domain.vo.SysLogOperateVo;

/**
 * 操作日志接口
 * @author qun
 */
public interface ISysLogOperateService extends BaseService<SysLogOperate> {

    /**
     * 分页查询
     * @param sysLogOperatePageQuery
     * @return
     */
    PageVo<SysLogOperateVo> listByPage(SysLogOperatePageQuery sysLogOperatePageQuery);

    /**
     * 日志信息
     * @param logOperateId
     * @return
     */
    SysLogOperateVo selectByLogOperateId(Long logOperateId);
}
