package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.system.domain.entity.SysMessageUser;
import com.shumi365.digital.system.domain.vo.SysMessageUserVo;

/**
 * 消息用户管理接口
 * @author qun
 */
public interface ISysMessageUserService extends BaseService<SysMessageUser> {

    /**
     * 根据消息id和用户id查询
     * @param messageId
     * @param userId
     * @return
     */
    SysMessageUserVo selectMessageUserByMessageIdAndUserId(Long messageId, Long userId);

    /**
     * 根据id标记已读
     * @param ids
     */
    void readMessageUserByIds(Long userId, Long[] ids);

    /**
     * 根据用户id标记已读
     * @param userId
     * @param userId
     */
    void readMessageUserByUserId(Long userId);

    /**
     * 根据id删除(回收站)
     * @param ids
     */
    void recycleMessageUserByIds(Long userId, Long[] ids);

    /**
     * 根据用户id删除（回收站）
     * @param userId
     * @param userId
     */
    void recycleMessageUserByUserId(Long userId);

    /**
     * 根据id删除
     *
     * @param ids
     */
    void deleteMessageUserByIds(Long[] ids);

    /**
     * 根据消息id删除
     * @param messageId
     */
    void deleteMessageUserByMessageId(Long messageId);

    /**
     * 根据用户id删除
     * @param userId
     */
    void deleteMessageUserByUserId(Long userId);


}