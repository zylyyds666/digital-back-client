package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.system.domain.dto.SysRoleMenuAddDTO;
import com.shumi365.digital.system.domain.entity.SysRoleMenu;

/**
 * 角色菜单接口
 * @author qun
 */
public interface ISysRoleMenuService extends BaseService<SysRoleMenu> {

    /**
     * 通过roleId删除
     * @param roleId
     */
    void deleteByRoleId(Long roleId);

    /**
     * 添加角色菜单
     * @param addDTO
     */
    void addSysRoleMenu(SysRoleMenuAddDTO addDTO);
}