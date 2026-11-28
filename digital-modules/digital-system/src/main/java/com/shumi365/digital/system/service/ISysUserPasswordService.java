package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.system.domain.dto.SysUserPasswordAddDTO;
import com.shumi365.digital.system.domain.entity.SysUserPassword;

/**
 * 用户密码记录接口
 * @author qun
 */
public interface ISysUserPasswordService extends BaseService<SysUserPassword> {

    /**
     * 添加
     * @param addDTO
     */
    void addSysUserPassword(SysUserPasswordAddDTO addDTO);

    /**
     * 最近是否存在
     *
     * @param userId
     * @param password
     * @return
     */
    boolean existsTecently(Long userId, String password);
}
