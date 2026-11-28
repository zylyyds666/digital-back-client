package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysMenu;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 菜单Mapper
 * @author qun
 */
public interface SysMenuMapper extends BaseMapperPlus<SysMenu> {

    @Select("select IFNULL(max(sort_num), 0) from sys_menu where del_flag=0")
    int selectMaxSortNum();

    /**
     * 通过用户id获取
     * @param userId
     * @return
     */
    @Select("SELECT m.* "
            + " FROM sys_menu m "
            + " LEFT JOIN sys_role_menu rm ON rm.menu_id = m.id "
            + " LEFT JOIN sys_user_role ur ON ur.role_id = rm.role_id "
            + " WHERE m.del_flag = 0 "
            + " AND m.status = 0 "
            + " AND ur.user_id = #{userId} "
            + " ORDER BY m.parent_id, m.sort_num, m.create_time ")
    List<SysMenu> selectMenuListByUserId(@Param("userId") Long userId);

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId 角色ID
     * @return
     */
    @Select("SELECT m.* "
            + " FROM sys_menu m "
            + " LEFT JOIN sys_role_menu rm ON rm.menu_id = m.id "
            + " WHERE m.del_flag = 0 "
            + " AND rm.role_id = #{roleId} "
            + " ORDER BY m.parent_id, m.sort_num, m.create_time ")
    List<SysMenu> selectMenuListByRoleId(@Param("roleId") Long roleId);

    /**
     * 通过用户id获取
     *
     * @param userId
     * @return 选中菜单列表
     */
    @Select("SELECT  m.id "
            + " FROM sys_menu m "
            + " LEFT JOIN sys_role_menu rm ON rm.menu_id = m.id "
            + " LEFT JOIN sys_user_role ur ON ur.role_id = rm.role_id "
            + " WHERE m.del_flag = 0 "
            + " AND m.status = 0 "
            + " AND ur.user_id = #{userId} "
            + " ORDER BY m.parent_id, m.sort_num, m.create_time ")
    List<Long> selectMenuIdsByUserId(@Param("userId") Long userId);

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId 角色ID
     * @return 选中菜单列表
     */
    @Select("SELECT m.id "
            + " FROM sys_menu m "
            + " LEFT JOIN sys_role_menu rm ON rm.menu_id = m.id "
            + " WHERE m.del_flag = 0 "
            + " AND rm.role_id = #{roleId} "
            + " ORDER BY m.parent_id, m.sort_num, m.create_time ")
    List<Long> selectMenuIdsByRoleId(@Param("roleId") Long roleId);


    /**
     * 通过用户id获取
     *
     * @param userId
     * @return 选中菜单列表
     */
    @Select("SELECT m.permission "
            + " FROM sys_menu m "
            + " LEFT JOIN sys_role_menu rm ON rm.menu_id = m.id "
            + " LEFT JOIN sys_user_role ur ON ur.role_id = rm.role_id "
            + " WHERE m.del_flag = 0 "
            + " AND m.status = 0 "
            + " AND m.permission IS NOT NULL "
            + " AND m.permission != '' "
            + " AND ur.user_id = #{userId} "
            + " ORDER BY m.parent_id, m.sort_num, m.create_time ")
    List<String> selectMenuPermissionsByUserId(@Param("userId") Long userId);

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId 角色ID
     * @return 选中菜单列表
     */
    @Select("SELECT m.permission "
            + " FROM sys_menu m "
            + " LEFT JOIN sys_role_menu rm ON rm.menu_id = m.id "
            + " WHERE m.del_flag = 0 "
            + " AND m.permission IS NOT NULL "
            + " AND m.permission != '' "
            + " AND rm.role_id = #{roleId} "
            + " ORDER BY m.parent_id, m.sort_num, m.create_time ")
    List<String> selectMenuPermissionsByRoleId(@Param("roleId") Long roleId);
}
