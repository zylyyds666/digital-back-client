package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.system.domain.dto.SysUserRoleAddDTO;
import com.shumi365.digital.system.domain.entity.SysUserRole;
import com.shumi365.digital.system.domain.vo.SysUserRoleVo;

import java.util.List;

/**
 * @author qun
 */
public interface ISysUserRoleService extends BaseService<SysUserRole> {

    /**
     * 通过用户id获取
     * @param userId
     * @return
     */
    List<SysUserRoleVo> listByUserId(Long userId);

    /**
     * 通过角色id获取
     * @param roleId
     * @return
     */
    List<SysUserRoleVo> listByRoleId(Long roleId);

    /**
     * 删除用户角色
     * @param userId
     */
    void deleteByUserId(Long userId);

    /**
     * 添加用户角色
     * @param addDTO
     */
    void addSysUserRole(SysUserRoleAddDTO addDTO);
}
