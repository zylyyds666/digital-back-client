package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.system.domain.dto.SysUserRoleAddDTO;
import com.shumi365.digital.system.domain.entity.SysRole;
import com.shumi365.digital.system.domain.entity.SysUserRole;
import com.shumi365.digital.system.domain.vo.SysUserRoleVo;
import com.shumi365.digital.system.mapper.SysRoleMapper;
import com.shumi365.digital.system.mapper.SysUserRoleMapper;
import com.shumi365.digital.system.service.ISysUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * @author qun
 */
@Slf4j
@Service
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements ISysUserRoleService {

    @Autowired(required = false)
    private SysRoleMapper sysRoleMapper;

    @Override
    public List<SysUserRoleVo> listByUserId(Long userId) {
        List<SysUserRole> list = list(new LambdaQueryWrapper<SysUserRole>()
                .eq(SysUserRole::getUserId, userId)
                .orderByAsc(SysUserRole::getRoleId));
        convertDict(list);

        return BeanUtil.copyToList(list, SysUserRoleVo.class);
    }

    @Override
    public List<SysUserRoleVo> listByRoleId(Long roleId) {
        List<SysUserRole> list = list(new LambdaQueryWrapper<SysUserRole>()
                .eq(SysUserRole::getRoleId, roleId)
                .orderByAsc(SysUserRole::getUserId));
        convertDict(list);

        return BeanUtil.copyToList(list, SysUserRoleVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByUserId(Long userId) {
        baseMapper.deleteByUserId(userId);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysUserRole(SysUserRoleAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        addDTO.validate();

        Long userId = addDTO.getUserId();

        // 首先删除
        remove(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));

        Long[] roleIds = addDTO.getRoleId();
        if (ArrayUtil.isNotEmpty(roleIds)) {
            List<SysUserRole> list = new ArrayList<>();
            for (Long roleId : roleIds) {
                if (sysRoleMapper.exists(new LambdaQueryWrapper<SysRole>().eq(SysRole::getId, roleId))) {
                    list.add(new SysUserRole().setUserId(userId).setRoleId(roleId));
                }
            }
            saveBatch(list);
        }
    }

    public void convertDict(List<SysUserRole> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((SysUserRole sysUserRole) -> {
                convertDict(sysUserRole);
            });
        }
    }

    public void convertDict(SysUserRole sysUserRole) {
        if (null == sysUserRole) {
            return ;
        }

        SysRole sysRole = sysRoleMapper.selectById(sysUserRole.getRoleId());
        if (null != sysRole) {
            sysUserRole.setRoleName(sysRole.getRoleName());
        }
    }
}
