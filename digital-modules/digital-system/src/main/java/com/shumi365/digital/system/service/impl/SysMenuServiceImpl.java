package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.MenuTreeVo;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysMenuAddDTO;
import com.shumi365.digital.system.domain.dto.SysMenuUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysMenu;
import com.shumi365.digital.system.domain.entity.SysRoleMenu;
import com.shumi365.digital.system.domain.query.SysMenuPageQuery;
import com.shumi365.digital.system.domain.query.SysMenuQuery;
import com.shumi365.digital.system.domain.vo.SysMenuVo;
import com.shumi365.digital.system.mapper.SysMenuMapper;
import com.shumi365.digital.system.mapper.SysRoleMenuMapper;
import com.shumi365.digital.system.service.ISysMenuService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author qun
 */
@Slf4j
@Service
public class SysMenuServiceImpl extends BaseServiceImpl<SysMenuMapper, SysMenu> implements ISysMenuService {

    @Autowired(required = false)
    private SysRoleMenuMapper sysRoleMenuMapper;


    @Override
    public List<SysMenuVo> selectMenuListByUserId(Long userId) {
        return BeanUtil.copyToList(baseMapper.selectMenuListByUserId(userId), SysMenuVo.class);
    }

    @Override
    public List<SysMenuVo> selectMenuListByRoleId(Long roleId) {
        return BeanUtil.copyToList(baseMapper.selectMenuListByRoleId(roleId), SysMenuVo.class);
    }

    @Override
    public List<Long> selectMenuIdsByUserId(Long userId) {
        return baseMapper.selectMenuIdsByUserId(userId);
    }

    @Override
    public List<Long> selectMenuIdsByRoleId(Long roleId) {
        return baseMapper.selectMenuIdsByRoleId(roleId);
    }

    @Override
    public List<String> selectMenuPermissionsByUserId(Long userId) {
        return baseMapper.selectMenuPermissionsByUserId(userId);
    }

    @Override
    public List<String> selectMenuPermissionsByRoleId(Long roleId) {
        return baseMapper.selectMenuPermissionsByRoleId(roleId);
    }

    @Override
    public List<MenuTreeVo> selectTree(SysMenuQuery menuQuery) {
        List<SysMenu> list = list(menuQuery.toLambdaQueryWrapper());

        return getMenuTreeList(0L, list);
    }

    /**
     * 生成菜单树
     *
     * @param parentId
     * @param list
     * @return
     */
    private List<MenuTreeVo> getMenuTreeList(Long parentId, List<SysMenu> list) {
        if (CollUtil.isEmpty(list)) {
            return ListUtil.empty();
        }

        List<SysMenu> newList = list.stream().filter(menu -> ObjUtil.equal(menu.getParentId(), parentId)).collect(Collectors.toList());
        List<MenuTreeVo> menuList = BeanUtil.copyToList(newList, MenuTreeVo.class);
        if (CollUtil.isNotEmpty(menuList)) {
            menuList.stream().forEach(vo -> {
                List<MenuTreeVo> tempList = getMenuTreeList(vo.getId(), list);
                if (CollUtil.isNotEmpty(tempList)) {
                    vo.setChildren(tempList);
                }
            });
        }

        return menuList;
    }

    @Override
    public PageVo<SysMenuVo> listByPage(SysMenuPageQuery sysMenuPageQuery) {
        Page<SysMenu> page = page(sysMenuPageQuery.toPage(), sysMenuPageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(BeanUtil.copyToList(page.getRecords(), SysMenuVo.class), page.getTotal());
    }

    @Override
    public SysMenuVo selectMenuById(Long id) {
        return BeanUtil.copyProperties(getById(id), SysMenuVo.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addSysMenu(SysMenuAddDTO sysMenuAddDTO) {
        if (null == sysMenuAddDTO) {
            throw new MyException("参数不能为空");
        }
        sysMenuAddDTO.validate();
        checkMenuTitleUnique(null, sysMenuAddDTO.getParentId(), sysMenuAddDTO.getTitle());
        checkMenuNameUnique(null, sysMenuAddDTO.getName());
        checkMenuPathUnique(null, sysMenuAddDTO.getPath());

        if (null == sysMenuAddDTO.getSortNum()) {
            sysMenuAddDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(null, sysMenuAddDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysMenu::getSortNum, sysMenuAddDTO.getSortNum()).update();
            }
        }

        SysMenu sysMenu = BeanUtil.toBean(sysMenuAddDTO, SysMenu.class);
        save(sysMenu);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSysMenu(SysMenuUpdateDTO sysMenuUpdateDTO) {
        if (null == sysMenuUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        sysMenuUpdateDTO.validate();
        Long menuId = sysMenuUpdateDTO.getId();
        checkMenuTitleUnique(menuId, sysMenuUpdateDTO.getParentId(), sysMenuUpdateDTO.getTitle());
        checkMenuNameUnique(menuId, sysMenuUpdateDTO.getName());
        checkMenuPathUnique(menuId, sysMenuUpdateDTO.getPath());
        checkParentIdConflict(menuId, sysMenuUpdateDTO.getParentId());

        if (null == sysMenuUpdateDTO.getSortNum()) {
            sysMenuUpdateDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(menuId, sysMenuUpdateDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysMenu::getSortNum, sysMenuUpdateDTO.getSortNum()).update();
            }
        }

        SysMenu sysMenu = BeanUtil.toBean(sysMenuUpdateDTO, SysMenu.class);
        updateById(sysMenu);
    }

    @Override
    public void deleteSysMenuByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long menuId : ids) {
            SysMenu sysMenu = getById(menuId);
            if (null != sysMenu) {
                hasChildByMenuId(menuId);
                checkMenuExistRole(menuId);

                baseMapper.deleteById(menuId);
            }
        }
    }

    @Override
    public boolean existsSortNum(Long id, int sortNum) {
        return baseMapper.exists(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getSortNum, sortNum).ne(null != id, SysMenu::getId, id));
    }

    @Override
    public int selectMaxSortNum() {
        return baseMapper.selectMaxSortNum();
    }

    @Override
    public void hasChildByMenuId(Long menuId) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getParentId, menuId));
        if (exists) {
            throw new MyException("存在子菜单,不允许删除");
        }
    }

    @Override
    public void checkMenuExistRole(Long menuId) {
        boolean exists = sysRoleMenuMapper.exists(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getMenuId, menuId));
        if (exists) {
            throw new MyException("菜单已分配给角色,不允许删除");
        }
    }

    @Override
    public void checkParentIdConflict(Long menuId, Long parentId) {
        if (null != menuId && null != parentId && menuId.equals(parentId)) {
            throw new MyException("上级菜单不能选择自己");
        }
    }

    @Override
    public void checkMenuTitleUnique(Long id, Long parentId, String title) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getParentId, parentId).eq(SysMenu::getTitle, title).ne(null != id, SysMenu::getId, id));
        if (exists) {
            throw new MyException("菜单名称已存在:{}", title);
        }
    }

    @Override
    public void checkMenuNameUnique(Long id, String name) {
        if (StrUtil.isNotBlank(name)) {
            boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getName, name).isNotNull(SysMenu::getName).ne(null != id, SysMenu::getId, id));
            if (exists) {
                throw new MyException("路由名称已存在:{}", name);
            }
        }
    }

    @Override
    public void checkMenuPathUnique(Long id, String path) {
        if (StrUtil.isNotBlank(path)) {
            boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getPath, path).isNotNull(SysMenu::getPath).ne(null != id, SysMenu::getId, id));
            if (exists) {
                throw new MyException("组件路径已存在:{}", path);
            }
        }
    }
}
