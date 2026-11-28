package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysRole;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 角色Mapper
 * @author qun
 */
public interface SysRoleMapper extends BaseMapperPlus<SysRole> {

    @Select("select IFNULL(max(sort_num), 0) from sys_role where del_flag=0")
    int selectMaxSortNum();

    /**
     * 通过用户id获取
     * @param userId
     * @return
     */
    @Select("SELECT r.* "
            + " FROM sys_role r "
            + " LEFT JOIN sys_user_role ur ON ur.role_id = r.id "
            + " WHERE r.del_flag = 0 "
            + " AND ur.user_id = #{userId} "
            + " ORDER BY r.sort_num, r.create_time ")
    List<SysRole> selectRoleListByUserId(@Param("userId") Long userId);

    /**
     * 通过用户id获取
     * @param userId
     * @return
     */
    @Select("SELECT r.id "
            + " FROM sys_role r "
            + " LEFT JOIN sys_user_role ur ON ur.role_id = r.id "
            + " WHERE r.del_flag = 0 "
            + " AND ur.user_id = #{userId} "
            + " ORDER BY r.sort_num, r.create_time ")
    List<Long> selectRoleIdsByUserId(@Param("userId") Long userId);

    /**
     * 通过用户id获取
     * @param userId
     * @return
     */
    @Select("SELECT r.role_code "
            + " FROM sys_role r "
            + " LEFT JOIN sys_user_role ur ON ur.role_id = r.id "
            + " WHERE r.del_flag = 0 "
            + " AND ur.user_id = #{userId} "
            + " ORDER BY r.sort_num, r.create_time ")
    List<String> selectRoleCodesByUserId(@Param("userId") Long userId);
}
