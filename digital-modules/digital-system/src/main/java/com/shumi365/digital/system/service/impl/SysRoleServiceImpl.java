package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysRoleAddDTO;
import com.shumi365.digital.system.domain.dto.SysRoleUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysRole;
import com.shumi365.digital.system.domain.entity.SysRoleMenu;
import com.shumi365.digital.system.domain.entity.SysUserRole;
import com.shumi365.digital.system.domain.query.SysRolePageQuery;
import com.shumi365.digital.system.domain.vo.SysRoleVo;
import com.shumi365.digital.system.mapper.SysRoleMapper;
import com.shumi365.digital.system.mapper.SysRoleMenuMapper;
import com.shumi365.digital.system.mapper.SysUserRoleMapper;
import com.shumi365.digital.system.service.ISysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 角色接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysRoleServiceImpl extends BaseServiceImpl<SysRoleMapper, SysRole> implements ISysRoleService {

    @Autowired(required = false)
    private SysUserRoleMapper sysUserRoleMapper;

    @Autowired(required = false)
    private SysRoleMenuMapper sysRoleMenuMapper;


    @Override
    public List<SysRoleVo> selectRoleListByUserId(Long userId) {
        return BeanUtil.copyToList(baseMapper.selectRoleListByUserId(userId), SysRoleVo.class);
    }

    @Override
    public List<Long> selectRoleIdsByUserId(Long userId) {
        return baseMapper.selectRoleIdsByUserId(userId);
    }

    @Override
    public List<String> selectRoleCodesByUserId(Long userId) {
        return baseMapper.selectRoleCodesByUserId(userId);
    }

    @Override
    public PageVo<SysRoleVo> listByPage(SysRolePageQuery sysRolePageQuery) {
        Page<SysRole> page = page(sysRolePageQuery.toPage(), sysRolePageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(BeanUtil.copyToList(page.getRecords(), SysRoleVo.class), page.getTotal());
    }

    @Override
    public SysRoleVo selectRoleById(Long roleId) {
        return BeanUtil.copyProperties(getById(roleId), SysRoleVo.class);
    }

    @Override
    public List<SysRoleVo> selectList() {
        return BeanUtil.copyToList(list(new LambdaQueryWrapper<SysRole>().orderByAsc(SysRole::getSortNum).orderByDesc(SysRole::getCreateTime)), SysRoleVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysRole(SysRoleAddDTO sysRoleAddDTO) {
        if (null == sysRoleAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysRoleAddDTO.validate();
        // 检测是否唯一
        checkRoleNameUnique(null, sysRoleAddDTO.getRoleName());
        checkRoleCodeUnique(null, sysRoleAddDTO.getRoleCode());

        if (null == sysRoleAddDTO.getSortNum()) {
            sysRoleAddDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(null, sysRoleAddDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysRole::getSortNum, sysRoleAddDTO.getSortNum()).update();
            }
        }

        SysRole sysRole = BeanUtil.toBean(sysRoleAddDTO, SysRole.class);
        save(sysRole);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysRole(SysRoleUpdateDTO sysRoleUpdateDTO) {
        if (null == sysRoleUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysRoleUpdateDTO.validate();
        Long id = sysRoleUpdateDTO.getId();
        // 检测是否唯一
        checkRoleNameUnique(null, sysRoleUpdateDTO.getRoleName());
        checkRoleCodeUnique(null, sysRoleUpdateDTO.getRoleCode());

        if (null == sysRoleUpdateDTO.getSortNum()) {
            sysRoleUpdateDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(id, sysRoleUpdateDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysRole::getSortNum, sysRoleUpdateDTO.getSortNum()).update();
            }
        }

        SysRole sysRole = getById(id);
        if (null == sysRole) {
            throw new MyException("数据不存在,id:{}", id);
        }

        BeanUtil.copyProperties(sysRoleUpdateDTO, sysRole, "id");

        updateById(sysRole);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysRoleByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long roleId : ids) {
            SysRole sysRole = getById(roleId);
            if (null != sysRole) {
                checkRoleExistUser(roleId, sysRole.getRoleName());
                // 删除关联的权限
                sysRoleMenuMapper.delete(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, roleId));
                // 删除角色
                baseMapper.deleteById(roleId);
            }
        }
    }

    @Override
    public boolean existsSortNum(Long id, int sortNum) {
        return baseMapper.exists(new LambdaQueryWrapper<SysRole>().eq(SysRole::getSortNum, sortNum).ne(null != id, SysRole::getId, id));
    }

    @Override
    public int selectMaxSortNum() {
        return baseMapper.selectMaxSortNum();
    }

    @Override
    public void checkRoleExistUser(Long roleId, String roleName) {
        // 如果角色已分配给用户，则不能删除
        if (sysUserRoleMapper.exists(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getRoleId, roleId))) {
            throw new MyException("角色已分配给用户，请先取消分配，再删除角色，角色:{}", roleName);
        }
    }

    @Override
    public void checkRoleNameUnique(Long id, String roleName) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysRole>().eq(SysRole::getRoleName, roleName).ne(null != id, SysRole::getId, id));
        if (exists) {
            throw new MyException("角色名称已存在:{}", roleName);
        }
    }

    @Override
    public void checkRoleCodeUnique(Long id, String roleCode) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysRole>().eq(SysRole::getRoleCode, roleCode).ne(null != id, SysRole::getId, id));
        if (exists) {
            throw new MyException("角色编码已存在:{}", roleCode);
        }
    }
}
