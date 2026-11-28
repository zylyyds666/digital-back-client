package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysUserAddDTO;
import com.shumi365.digital.system.domain.dto.SysUserResetPassDTO;
import com.shumi365.digital.system.domain.dto.SysUserRoleTypeDTO;
import com.shumi365.digital.system.domain.dto.SysUserUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysUser;
import com.shumi365.digital.system.domain.query.SysUserPageQuery;
import com.shumi365.digital.system.domain.vo.SysUserVo;

import java.util.List;

/**
 * 用户接口
 * @author qun
 */
public interface ISysUserService extends BaseService<SysUser> {

    /**
     * 分页查询
     * @param sysUserPageQuery
     * @return
     */
    PageVo<SysUserVo> listByPage(SysUserPageQuery sysUserPageQuery);

    /**
     * 查询列表
     * @param sysUserPageQuery
     * @return
     */
    List<SysUserVo> selectList(SysUserPageQuery sysUserPageQuery);

    /**
     * 根据用户id获取
     * @param userId
     * @return
     */
    SysUserVo selectByUserId(Long userId);

    /**
     * 根据用户id获取
     * @param userId
     * @return
     */
    SysUserVo findByUserId(Integer userType, Long userId);

    /**
     * 通过用户名获取用户
     * @param userType
     * @param username
     * @return
     */
    SysUserVo findByUsername(Integer userType, String username);

    /**
     * 通过手机获取用户
     * @param userType
     * @param mobile
     * @return
     */
    SysUserVo findByMobile(Integer userType, String mobile);

    /**
     * 通过邮件获取用户
     * @param userType
     * @param email
     * @return
     */
    SysUserVo findByEmail(Integer userType, String email);

    /**
     * 通过机构Id获取用户
     * @param userType
     * @param institutionId
     * @return
     */
    SysUserVo findByInstitutionId(Integer userType, Long institutionId);

    /**
     * 添加
     * @param sysUserAddDTO
     */
    void addSysUser(SysUserAddDTO sysUserAddDTO);

    /**
     * 修改
     * @param sysUserUpdateDTO
     */
    void updateSysUser(SysUserUpdateDTO sysUserUpdateDTO);

    /**
     * 重置密码
     * @param sysUserResetPassDTO
     */
    void resetUserPass(SysUserResetPassDTO sysUserResetPassDTO);

    /**
     * 禁用用户
     * @param ids
     */
    void disableUser(Integer userType, Long[] ids);

    /**
     * 启用用户
     * @param ids
     */
    void enableUser(Integer userType, Long[] ids);

    /**
     * 设置用户角色类型
     * @param sysUserRoleTypeDTO
     */
    void updateRoleType(SysUserRoleTypeDTO sysUserRoleTypeDTO);


    /**
     * 计数
     * @param sysUserPageQuery
     * @return
     */
    long countUser(SysUserPageQuery sysUserPageQuery);

    /**
     * 根据用户名和用户类型查询是否存在
     * @param id
     * @param userType
     * @param username
     * @return
     */
    boolean existsByUsername(Long id, Integer userType, String username);


    /**
     * 根据用户名和用户类型和是否超级管理员查询是否存在
     * @param userType
     * @param username
     * @param adminFlag
     * @return
     */
    boolean existsByUsernameAndAdminFlag(Integer userType, String username,Integer adminFlag);


    /**
     * 根据用手机号和用户类型和是否超级管理员查询是否存在
     * @param userType
     * @param mobile
     * @param adminFlag
     * @return
     */
    boolean existsByMobileAndAdminFlag(Integer userType, String mobile,Integer adminFlag);
    /**
     * 根据手机号和用户类型查询是否存在
     * @param id
     * @param userType
     * @param mobile
     * @return
     */
    boolean existsByMobile(Long id, Integer userType, String mobile);

    /**
     * 根据邮箱和用户类型查询是否存在
     * @param id
     * @param userType
     * @param email
     * @return
     */
    boolean existsByEmail(Long id, Integer userType, String email);

    /**
     * 判断用户名唯一
     * @param id
     * @param userType
     * @param username
     */
    void checkUsernameUnique(Long id, Integer userType, String username);

    /**
     * 判断手机号唯一
     * @param id
     * @param userType
     * @param mobile
     */
    void checkMobileUnique(Long id, Integer userType, String mobile);

    /**
     * 判断邮箱唯一
     * @param id
     * @param userType
     * @param email
     */
    void checkEmailUnique(Long id, Integer userType, String email);
}
