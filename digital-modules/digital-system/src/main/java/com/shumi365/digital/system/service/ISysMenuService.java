package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.MenuTreeVo;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysMenuAddDTO;
import com.shumi365.digital.system.domain.dto.SysMenuUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysMenu;
import com.shumi365.digital.system.domain.query.SysMenuPageQuery;
import com.shumi365.digital.system.domain.query.SysMenuQuery;
import com.shumi365.digital.system.domain.vo.SysMenuVo;

import java.util.List;

/**
 * @author qun
 */
public interface ISysMenuService extends BaseService<SysMenu> {

    /**
     * 通过用户id查询菜单
     * @param userId
     * @return
     */
    List<SysMenuVo> selectMenuListByUserId(Long userId);

    /**
     * 根据角色id查询菜单
     * @param roleId
     * @return
     */
    List<SysMenuVo> selectMenuListByRoleId(Long roleId);

    /**
     * 通过用户id查询菜单
     * @param userId
     * @return
     */
    List<Long> selectMenuIdsByUserId(Long userId);

    /**
     * 根据角色id查询菜单
     * @param roleId
     * @return
     */
    List<Long> selectMenuIdsByRoleId(Long roleId);

    /**
     * 通过用户id查询菜单
     * @param userId
     * @return
     */
    List<String> selectMenuPermissionsByUserId(Long userId);

    /**
     * 根据角色id查询菜单
     * @param roleId
     * @return
     */
    List<String> selectMenuPermissionsByRoleId(Long roleId);

    /**
     * 查询菜单树
     *
     * @param menuQuery
     * @return
     */
    List<MenuTreeVo> selectTree(SysMenuQuery menuQuery);

    /**
     * 分页查询
     * @param sysMenuPageQuery
     * @return
     */
    PageVo<SysMenuVo> listByPage(SysMenuPageQuery sysMenuPageQuery);

    /**
     * 根据Id获取
     * @param id
     * @return
     */
    SysMenuVo selectMenuById(Long id);

    /**
     * 添加
     * @param sysMenuAddDTO
     */
    void addSysMenu(SysMenuAddDTO sysMenuAddDTO);

    /**
     * 修改
     * @param sysMenuUpdateDTO
     */
    void updateSysMenu(SysMenuUpdateDTO sysMenuUpdateDTO);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysMenuByIds(Long[] ids);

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
     * 是否存在菜单子节点
     *
     * @param menuId 菜单ID
     * @return
     */
    void hasChildByMenuId(Long menuId);

    /**
     * 查询菜单是否存在角色
     *
     * @param menuId 菜单ID
     * @return
     */
    void checkMenuExistRole(Long menuId);

    /**
     * 判断菜单id和父菜单id是否一样
     * @param menuId
     * @param parentId
     */
    void checkParentIdConflict(Long menuId, Long parentId);

    /**
     * 根据parentId和title判断是否唯一
     * @param id
     * @param parentId
     * @param title
     */
    void checkMenuTitleUnique(Long id, Long parentId, String title);

    /**
     * 根据name判断是否唯一
     * @param id
     * @param name
     */
    void checkMenuNameUnique(Long id, String name);


    /**
     * 根据path判断是否唯一
     * @param id
     * @param path
     */
    void checkMenuPathUnique(Long id, String path);

}
