package com.shumi365.digital.system.service.impl;

import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.system.domain.dto.SysRoleMenuAddDTO;
import com.shumi365.digital.system.domain.entity.SysMenu;
import com.shumi365.digital.system.domain.entity.SysRoleMenu;
import com.shumi365.digital.system.mapper.SysMenuMapper;
import com.shumi365.digital.system.mapper.SysRoleMenuMapper;
import com.shumi365.digital.system.service.ISysRoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 角色菜单接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysRoleMenuServiceImpl extends BaseServiceImpl<SysRoleMenuMapper, SysRoleMenu>  implements ISysRoleMenuService {

    @Autowired(required = false)
    private SysMenuMapper sysMenuMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByRoleId(Long roleId) {
        baseMapper.deleteByRoleId(roleId);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysRoleMenu(SysRoleMenuAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        addDTO.validate();
        Long roleId = addDTO.getRoleId();
        // 首先删除角色菜单
        deleteByRoleId(roleId);

        Long[] menuIds = addDTO.getMenuIds();
        if (ArrayUtil.isNotEmpty(menuIds)) {
            List<SysRoleMenu> list = new ArrayList<>();
            for (Long menuId : menuIds) {
                if (sysMenuMapper.exists(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getId, menuId))) {
                    list.add(new SysRoleMenu().setRoleId(roleId).setMenuId(menuId));
                }
            }
            saveBatch(list);
        }
    }
}