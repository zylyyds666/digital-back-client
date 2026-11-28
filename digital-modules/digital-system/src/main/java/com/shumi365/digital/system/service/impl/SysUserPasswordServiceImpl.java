package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.system.domain.dto.SysUserPasswordAddDTO;
import com.shumi365.digital.system.domain.entity.SysUserPassword;
import com.shumi365.digital.system.mapper.SysUserPasswordMapper;
import com.shumi365.digital.system.service.ISysUserPasswordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户密码记录接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysUserPasswordServiceImpl extends BaseServiceImpl<SysUserPasswordMapper, SysUserPassword> implements ISysUserPasswordService {

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysUserPassword(SysUserPasswordAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        SysUserPassword sysUserPassword = BeanUtil.toBean(addDTO, SysUserPassword.class);
        save(sysUserPassword);
    }

    @Override
    public boolean existsTecently(Long userId, String password) {
        if (ObjUtil.isNull(userId) || StrUtil.isBlank(password)) {
            return false;
        }

        return exists(new LambdaQueryWrapper<SysUserPassword>()
                .eq(SysUserPassword::getUserId, userId)
                .eq(SysUserPassword::getPassword, password)
                .orderByDesc(SysUserPassword::getCreateTime)
                .last("limit 5"));
    }
}
