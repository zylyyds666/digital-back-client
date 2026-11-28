package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysRoleMenu;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

/**
 * 角色菜单Mapper
 * @author qun
 */
public interface SysRoleMenuMapper extends BaseMapperPlus<SysRoleMenu> {

    /**
     * 通过roleId删除
     * @param roleId
     */
    @Delete("DELETE FROM sys_role_menu WHERE role_id = #{roleId} ")
    int deleteByRoleId(@Param("roleId") Long roleId);
}