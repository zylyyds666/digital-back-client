package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.system.domain.entity.SysMessage;
import com.shumi365.digital.system.domain.entity.SysMessageUser;
import com.shumi365.digital.system.domain.vo.SysMessageUserVo;
import com.shumi365.digital.system.mapper.SysMessageMapper;
import com.shumi365.digital.system.mapper.SysMessageUserMapper;
import com.shumi365.digital.system.service.ISysMessageUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 消息用户管理接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysMessageUserServiceImpl extends BaseServiceImpl<SysMessageUserMapper, SysMessageUser> implements ISysMessageUserService {

    @Autowired(required = false)
    private SysMessageMapper sysMessageMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public SysMessageUserVo selectMessageUserByMessageIdAndUserId(Long messageId, Long userId) {
        SysMessageUser sysMessageUser = getOne(new LambdaQueryWrapper<SysMessageUser>()
                .eq(SysMessageUser::getMessageId, messageId)
                .eq(SysMessageUser::getUserId, userId), false);

        if (null == sysMessageUser) {
            SysMessage sysMessage = sysMessageMapper.selectById(messageId);
            if (null != sysMessage) {
                sysMessageUser = new SysMessageUser();
                sysMessageUser.setMessageId(messageId);
                sysMessageUser.setUserId(userId);

                save(sysMessageUser);
            }
        }

        return BeanUtil.copyProperties(sysMessageUser, SysMessageUserVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void readMessageUserByIds(Long userId, Long[] ids) {
        if (ArrayUtil.isNotEmpty(ids)) {
            for (Long id : ids) {
                SysMessageUser sysMessageUser = getById(id);
                if (null != sysMessageUser && ObjUtil.equal(sysMessageUser.getUserId(), userId) && ObjUtil.equal(YesOrNoStatusEnum.NO.getValue(), sysMessageUser.getReadFlag())) {
                    sysMessageUser.setReadFlag(YesOrNoStatusEnum.YES.getValue());
                    updateById(sysMessageUser);
                }
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void readMessageUserByUserId(Long userId) {
        if (ObjUtil.isNotNull(userId)) {
            lambdaUpdate().set(SysMessageUser::getReadFlag, YesOrNoStatusEnum.YES.getValue())
                    .eq(SysMessageUser::getReadFlag, YesOrNoStatusEnum.NO.getValue())
                    .eq(SysMessageUser::getUserId, userId)
                    .update();
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void recycleMessageUserByIds(Long userId, Long[] ids) {
        if (ArrayUtil.isNotEmpty(ids)) {
            for (Long id : ids) {
                SysMessageUser sysMessageUser = getById(id);
                if (null != sysMessageUser && ObjUtil.equal(sysMessageUser.getUserId(), userId)) {
                    sysMessageUser.setStatus(DisableStatusEnum.DISABLE.getValue());
                    updateById(sysMessageUser);
                }
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void recycleMessageUserByUserId(Long userId) {
        lambdaUpdate()
                .set(SysMessageUser::getStatus, DisableStatusEnum.DISABLE.getValue())
                .eq(SysMessageUser::getUserId, userId)
                .eq(SysMessageUser::getStatus, DisableStatusEnum.NORMAL.getValue())
                .update();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteMessageUserByIds(Long[] ids) {
        for (Long id : ids) {
            SysMessageUser sysMessageUser = getById(id);
            if (null != sysMessageUser) {
                removeById(id);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteMessageUserByMessageId(Long messageId) {
        remove(new LambdaQueryWrapper<SysMessageUser>().eq(SysMessageUser::getMessageId, messageId));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteMessageUserByUserId(Long userId) {
        remove(new LambdaQueryWrapper<SysMessageUser>().eq(SysMessageUser::getUserId, userId));
    }
}