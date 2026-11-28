package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.MessageTemplateTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.system.domain.entity.SysMessageSetting;
import com.shumi365.digital.system.domain.vo.SysMessageSettingVo;
import com.shumi365.digital.system.mapper.SysMessageSettingMapper;
import com.shumi365.digital.system.service.ISysMessageSettingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 消息设置管理接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysMessageSettingServiceImpl extends BaseServiceImpl<SysMessageSettingMapper, SysMessageSetting> implements ISysMessageSettingService {


    @Override
    public SysMessageSettingVo selectMessageSettingByUserIdAndMessageType(Long userId, String messageType) {
        MessageTemplateTypeEnum.validate(messageType);

        SysMessageSetting sysMessageSetting = getOne(new LambdaQueryWrapper<SysMessageSetting>()
                .eq(SysMessageSetting::getUserId, userId)
                .eq(SysMessageSetting::getMessageType, messageType), false);
        if (null == sysMessageSetting) {
            sysMessageSetting = new SysMessageSetting();

            sysMessageSetting.setUserId(userId);
            sysMessageSetting.setMessageType(messageType);

            save(sysMessageSetting);
        }

        return BeanUtil.copyProperties(sysMessageSetting, SysMessageSettingVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void openMessageSettingByUserIdAndMessageType(Long userId, String messageType) {
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户id不能为空");
        }
        MessageTemplateTypeEnum.validate(messageType);

        SysMessageSetting sysMessageSetting = getOne(new LambdaQueryWrapper<SysMessageSetting>()
                .eq(SysMessageSetting::getUserId, userId)
                .eq(SysMessageSetting::getMessageType, messageType), false);
        if (null == sysMessageSetting) {
            throw new MyException("设置不存在");
        }

        if (!ObjUtil.equal(DisableStatusEnum.NORMAL.getValue(), sysMessageSetting.getStatus())) {
            sysMessageSetting.setStatus(DisableStatusEnum.NORMAL.getValue());
            updateById(sysMessageSetting);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void closeMessageSettingByUserIdAndMessageType(Long userId, String messageType) {
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户id不能为空");
        }
        MessageTemplateTypeEnum.validate(messageType);

        SysMessageSetting sysMessageSetting = getOne(new LambdaQueryWrapper<SysMessageSetting>()
                .eq(SysMessageSetting::getUserId, userId)
                .eq(SysMessageSetting::getMessageType, messageType), false);
        if (null == sysMessageSetting) {
            throw new MyException("设置不存在");
        }

        if (!ObjUtil.equal(DisableStatusEnum.DISABLE.getValue(), sysMessageSetting.getStatus())) {
            sysMessageSetting.setStatus(DisableStatusEnum.DISABLE.getValue());
            updateById(sysMessageSetting);
        }
    }
}