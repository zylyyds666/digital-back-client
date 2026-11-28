package com.shumi365.digital.system.service;


import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.entity.SysLogLogin;
import com.shumi365.digital.system.domain.query.SysLogLoginPageQuery;
import com.shumi365.digital.system.domain.vo.SysLogLoginVo;

/**
 * 登录日志接口
 * @author qun
 */
public interface ISysLogLoginService extends BaseService<SysLogLogin> {

    /**
     * 分页查询
     * @param sysLogLoginPageQuery
     * @return
     */
    PageVo<SysLogLoginVo> listByPage(SysLogLoginPageQuery sysLogLoginPageQuery);

    /**
     * 根据id获取日志信息
     * @param logLoginId
     * @return
     */
    SysLogLoginVo selectByLogLoginId(Long logLoginId);
}
