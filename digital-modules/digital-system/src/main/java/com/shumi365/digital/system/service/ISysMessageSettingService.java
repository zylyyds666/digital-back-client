package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.system.domain.entity.SysMessageSetting;
import com.shumi365.digital.system.domain.vo.SysMessageSettingVo;

/**
 * 消息设置管理接口
 * @author qun
 */
public interface ISysMessageSettingService extends BaseService<SysMessageSetting> {

    /**
     * 根据用户id和消息类型查询
     * @param userId
     * @param messageType
     * @return
     */
    SysMessageSettingVo selectMessageSettingByUserIdAndMessageType(Long userId, String messageType);

    /**
     * 开启消息
     *
     * @param userId
     * @param messageType
     */
    void openMessageSettingByUserIdAndMessageType(Long userId, String messageType);

    /**
     * 关闭消息
     *
     * @param userId
     * @param messageType
     */
    void closeMessageSettingByUserIdAndMessageType(Long userId, String messageType);
}