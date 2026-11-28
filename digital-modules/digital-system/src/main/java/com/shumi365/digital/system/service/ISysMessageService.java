package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysMessageAddDTO;
import com.shumi365.digital.system.domain.dto.SysMessageUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysMessage;
import com.shumi365.digital.system.domain.query.SysMessagePageQuery;
import com.shumi365.digital.system.domain.query.SysMessageUserPageQuery;
import com.shumi365.digital.system.domain.vo.SysMessageVo;
import com.shumi365.digital.system.domain.vo.SysUserMessageVo;

/**
 * 消息管理接口
 * @author qun
 */
public interface ISysMessageService extends BaseService<SysMessage> {

    /**
     * 分页查询
     * @param pageQuery
     * @return
     */
    PageVo<SysMessageVo> listByPage(SysMessagePageQuery pageQuery);

    /**
     * 分页查询用户消息
     * @param pageQuery
     * @return
     */
    PageVo<SysUserMessageVo> listUserMessageByPage(SysMessageUserPageQuery pageQuery);

    /**
     * 根据消息Id获取
     * @param id
     * @return
     */
    SysMessageVo selectMessageById(Long id);

    /**
     * 根据消息Id和用户Id获取
     * @param id
     * @param userId
     * @return
     */
    SysUserMessageVo selectMessageByIdAndUserId(Long id, Long userId);

    /**
     * 添加消息
     * @param addDTO
     */
    void addMessage(SysMessageAddDTO addDTO);

    /**
     * 修改消息
     * @param updateDTO
     */
    void updateMessage(SysMessageUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysMessageByIds(Long[] ids);

    /**
     * 根据用户id删除
     * @param userId
     */
    void deleteSysMessageByUserId(Long userId);
}