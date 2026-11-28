package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysRoleAddDTO;
import com.shumi365.digital.system.domain.dto.SysRoleUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysRole;
import com.shumi365.digital.system.domain.query.SysRolePageQuery;
import com.shumi365.digital.system.domain.vo.SysRoleVo;

import java.util.List;

/**
 * 角色接口
 * @author qun
 */
public interface ISysRoleService extends BaseService<SysRole> {

    /**
     * 根据用户id查询角色
     * @param userId
     * @return
     */
    List<SysRoleVo> selectRoleListByUserId(Long userId);

    /**
     * 根据用户id查询角色
     * @param userId
     * @return
     */
    List<Long> selectRoleIdsByUserId(Long userId);

    /**
     * 根据用户id查询角色
     * @param userId
     * @return
     */
    List<String> selectRoleCodesByUserId(Long userId);

    /**
     * 分页查询
     * @param sysRolePageQuery
     * @return
     */
    PageVo<SysRoleVo> listByPage(SysRolePageQuery sysRolePageQuery);

    /**
     * 根据Id获取
     * @param id
     * @return
     */
    SysRoleVo selectRoleById(Long id);

    /**
     * 获取全部
     * @param
     * @return
     */
    List<SysRoleVo> selectList();

    /**
     * 添加
     * @param sysRoleAddDTO
     */
    void addSysRole(SysRoleAddDTO sysRoleAddDTO);

    /**
     * 修改
     * @param sysRoleUpdateDTO
     */
    void updateSysRole(SysRoleUpdateDTO sysRoleUpdateDTO);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysRoleByIds(Long[] ids);

    /**
     * 排序值是否存在
     * @param id
     * @param sortNum
     * @return
     */
    boolean existsSortNum(Long id, int sortNum);

    /**
     * 查询最大排序
     * @return
     */
    int selectMaxSortNum();

    /**
     * 查询角色是否分配用户
     *
     * @param roleId
     * @param roleName
     * @return
     */
    void checkRoleExistUser(Long roleId, String roleName);

    /**
     * 根据角色名称判断是否唯一
     * @param id
     * @param roleName
     * @return
     */
    void checkRoleNameUnique(Long id, String roleName);

    /**
     * 根据角色编号判断是否唯一
     * @param id
     * @param roleCode
     * @return
     */
    void checkRoleCodeUnique(Long id, String roleCode);
}
