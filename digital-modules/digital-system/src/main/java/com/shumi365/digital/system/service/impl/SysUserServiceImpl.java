package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import com.shumi365.digital.core.common.utils.ValidateUtil;
import com.shumi365.digital.system.domain.dto.*;
import com.shumi365.digital.system.domain.entity.SysUser;
import com.shumi365.digital.system.domain.query.SysUserPageQuery;
import com.shumi365.digital.system.domain.vo.SysUserVo;
import com.shumi365.digital.system.mapper.SysUserMapper;
import com.shumi365.digital.system.service.ISysUserPasswordService;
import com.shumi365.digital.system.service.ISysUserRoleService;
import com.shumi365.digital.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户接口实现
 *
 * @author qun
 */
@Slf4j
@Service
public class SysUserServiceImpl extends BaseServiceImpl<SysUserMapper, SysUser> implements ISysUserService {

    @Autowired
    private ISysUserRoleService sysUserRoleService;

    @Autowired
    private ISysUserPasswordService sysUserPasswordService;

    @Override
    public PageVo<SysUserVo> listByPage(SysUserPageQuery sysUserPageQuery) {
        Page<SysUser> page = page(sysUserPageQuery.toPage(), sysUserPageQuery.toLambdaQueryWrapper());
        convertDict(page.getRecords());

        return PageVoUtil.create(BeanUtil.copyToList(page.getRecords(), SysUserVo.class), page.getTotal());
    }

    @Override
    public List<SysUserVo> selectList(SysUserPageQuery sysUserPageQuery) {
        List<SysUser> list = list(sysUserPageQuery.toLambdaQueryWrapper());
        convertDict(list);

        return BeanUtil.copyToList(list, SysUserVo.class);
    }

    @Override
    public SysUserVo selectByUserId(Long userId) {
        SysUser sysUser = getById(userId);
        convertDict(sysUser);

        return BeanUtil.copyProperties(sysUser, SysUserVo.class);
    }

    @Override
    public SysUserVo findByUserId(Integer userType, Long userId) {
        SysUser sysUser = getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUserType, userType)
                .eq(SysUser::getId, userId)
                .orderByAsc(SysUser::getCreateTime), false);
        convertDict(sysUser);

        return BeanUtil.copyProperties(sysUser, SysUserVo.class);
    }

    @Override
    public SysUserVo findByUsername(Integer userType, String username) {
        SysUser sysUser = getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUserType, userType)
                .eq(SysUser::getUsername, username)
                .orderByAsc(SysUser::getCreateTime), false);
        convertDict(sysUser);

        return BeanUtil.copyProperties(sysUser, SysUserVo.class);
    }

    @Override
    public SysUserVo findByMobile(Integer userType, String mobile) {
        SysUser sysUser = getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUserType, userType)
                .eq(SysUser::getMobile, SmCryptoUtil.doSm4CbcEncrypt(mobile))
                .orderByAsc(SysUser::getCreateTime), false);
        convertDict(sysUser);

        return BeanUtil.copyProperties(sysUser, SysUserVo.class);
    }

    @Override
    public SysUserVo findByEmail(Integer userType, String email) {
        SysUser sysUser = getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUserType, userType)
                .eq(SysUser::getEmail, email)
                .orderByAsc(SysUser::getCreateTime), false);
        convertDict(sysUser);

        return BeanUtil.copyProperties(sysUser, SysUserVo.class);
    }

    @Override
    public SysUserVo findByInstitutionId(Integer userType, Long institutionId) {
        SysUser sysUser = getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUserType, userType)
                .eq(SysUser::getInstitutionId, institutionId)
                .orderByAsc(SysUser::getCreateTime), false);
        convertDict(sysUser);

        return BeanUtil.copyProperties(sysUser, SysUserVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysUser(SysUserAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();
        // 检测是否唯一
        checkUsernameUnique(null, addDTO.getUserType(), addDTO.getUsername());
        checkMobileUnique(null, addDTO.getUserType(), addDTO.getMobile());
        checkEmailUnique(null, addDTO.getUserType(), addDTO.getEmail());

        SysUser sysUser = BeanUtil.toBean(addDTO, SysUser.class);

        String passwordDecrypt = SmCryptoUtil.doSm2Decrypt(addDTO.getPassword());
        if (StrUtil.isBlank(passwordDecrypt)) {
            throw new MyException("密码解密失败");
        }
        // 校验密码是否符合规则
        ValidateUtil.checkPassword(passwordDecrypt);
        sysUser.setPassword(SmCryptoUtil.passwordEncryption(passwordDecrypt));
        save(sysUser);

        // 系统用户同时添加用户角色
        if (ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), sysUser.getUserType())) {
            sysUserRoleService.addSysUserRole(new SysUserRoleAddDTO(sysUser.getId(), addDTO.getRoleId()));
        } else if (ObjUtil.equal(UserTypeEnum.UNIT.getValue(), sysUser.getUserType())) {
            Long unitId = addDTO.getInstitutionId();
            if (ObjUtil.isNotNull(unitId)) {
                // 检验单位是否存在
            }
        } else if (ObjUtil.equal(UserTypeEnum.AGENT.getValue(), sysUser.getUserType())) {
            Long universityId = addDTO.getInstitutionId();
            if (ObjUtil.isNotNull(universityId)) {
                // 检验院校是否存在
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysUser(SysUserUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        // 检测是否唯一
        checkUsernameUnique(id, updateDTO.getUserType(), updateDTO.getUsername());
        checkMobileUnique(id, updateDTO.getUserType(), updateDTO.getMobile());
        checkEmailUnique(id, updateDTO.getUserType(), updateDTO.getEmail());

        SysUser sysUser = getById(id);
        if (null == sysUser) {
            throw new MyException("用户不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, sysUser, "id");

        updateById(sysUser);

        // 系统用户同时添加用户角色
        if (ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), sysUser.getUserType())) {
            sysUserRoleService.addSysUserRole(new SysUserRoleAddDTO(sysUser.getId(), updateDTO.getRoleId()));
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void resetUserPass(SysUserResetPassDTO resetPassDTO) {
        if (null == resetPassDTO) {
            throw new MyException("参数不能为空");
        }
        resetPassDTO.validate();
        Long userId = resetPassDTO.getId();

        String passwordHash;

        // 解密，并做哈希值
        String passwordDecrypt = SmCryptoUtil.doSm2Decrypt(resetPassDTO.getPassword());
        if (StrUtil.isBlank(passwordDecrypt)) {
            throw new MyException("密码解密失败");
        }
        String rePasswordDecrypt = SmCryptoUtil.doSm2Decrypt(resetPassDTO.getRePassword());
        if (StrUtil.isBlank(passwordDecrypt)) {
            throw new MyException("重复密码解密失败");
        }

        if (!StrUtil.equals(passwordDecrypt, rePasswordDecrypt)) {
            throw new MyException("二次密码不一致");
        }

        // 校验密码是否符合规则
        ValidateUtil.checkPassword(passwordDecrypt);

        passwordHash = SmCryptoUtil.passwordEncryption(passwordDecrypt);
        SysUserVo sysUserVo = findByUserId(resetPassDTO.getUserType(), userId);
        if (null == sysUserVo) {
            throw new MyException("用户不存在");
        }

        lambdaUpdate().set(SysUser::getPassword, passwordHash).eq(SysUser::getId, userId).update();

        // 添加密码记录
        sysUserPasswordService.addSysUserPassword(new SysUserPasswordAddDTO().setUserId(userId).setPassword(passwordHash));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void disableUser(Integer userType, Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }

        for (Long userId : ids) {
            SysUserVo sysUser = findByUserId(userType, userId);
            if (null != sysUser && !ObjUtil.equal(DisableStatusEnum.DISABLE.getValue(), sysUser.getStatus())) {
                lambdaUpdate().set(SysUser::getStatus, DisableStatusEnum.DISABLE.getValue()).eq(SysUser::getId, userId).update();
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void enableUser(Integer userType, Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }

        for (Long userId : ids) {
            SysUserVo sysUser = findByUserId(userType, userId);
            if (null != sysUser && !ObjUtil.equal(DisableStatusEnum.NORMAL.getValue(), sysUser.getStatus())) {
                lambdaUpdate().set(SysUser::getStatus, DisableStatusEnum.NORMAL.getValue()).eq(SysUser::getId, userId).update();
            }
        }
    }

    @Override
    public void updateRoleType(SysUserRoleTypeDTO sysUserRoleTypeDTO) {
        SysUserVo sysUser = selectByUserId(sysUserRoleTypeDTO.getId());
        if (null !=sysUser){
            lambdaUpdate().set(SysUser::getRoleType, sysUserRoleTypeDTO.getRoleType()).eq(SysUser::getId, sysUserRoleTypeDTO.getId()).update();
        }
    }

    @Override
    public long countUser(SysUserPageQuery sysUserPageQuery) {
        return count(sysUserPageQuery.toLambdaQueryWrapper());
    }

    @Override
    public boolean existsByUsername(Long id, Integer userType, String username) {
        return exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getUsername, username).ne(null != id, SysUser::getId, id));
    }

    @Override
    public boolean existsByUsernameAndAdminFlag(Integer userType, String username, Integer adminFlag) {
        return exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getUsername, username).eq(SysUser::getAdminFlag,adminFlag));
    }

    @Override
    public boolean existsByMobileAndAdminFlag(Integer userType, String mobile, Integer adminFlag) {
        return exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getMobile, SmCryptoUtil.doSm4CbcEncrypt(mobile)).eq(SysUser::getAdminFlag,adminFlag));
    }

    @Override
    public boolean existsByMobile(Long id, Integer userType, String mobile) {
        return exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getMobile, SmCryptoUtil.doSm4CbcEncrypt(mobile)).ne(null != id, SysUser::getId, id));
    }

    @Override
    public boolean existsByEmail(Long id, Integer userType, String email) {
        return exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getEmail, email).ne(null != id, SysUser::getId, id));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void checkUsernameUnique(Long id, Integer userType, String username) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getUsername, username).ne(null != id, SysUser::getId, id));
        if (exists) {
            throw new MyException("用户名已存在:{}", username);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void checkMobileUnique(Long id, Integer userType, String mobile) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getMobile, SmCryptoUtil.doSm4CbcEncrypt(mobile)).ne(null != id, SysUser::getId, id));
        if (exists) {
            throw new MyException("手机号已存在:{}", mobile);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void checkEmailUnique(Long id, Integer userType, String email) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserType, userType).eq(SysUser::getEmail, email).ne(null != id, SysUser::getId, id));
        if (exists) {
            throw new MyException("邮箱已存在:{}", email);
        }
    }

    public void convertDict(List<SysUser> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((SysUser sysUser) -> {
                convertDict(sysUser);
            });
        }
    }

    public void convertDict(SysUser sysUser) {
        if (null == sysUser) {
            return;
        }
    }
}
