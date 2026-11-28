package com.shumi365.digital.biz.sms.register.service;

import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactGroupAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactGroupUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContactGroup;
import com.shumi365.digital.core.base.BaseService;

import java.util.List;

/**
 * 通讯录联系组管理接口
 */
public interface ISmsRegisterCustomContactGroupService extends BaseService<SmsRegisterCustomContactGroup> {

    /**
     * 查询树形分组列表（按客户）
     * @param customerId 客户Id
     * @return 树形分组列表
     */
    List<SmsRegisterCustomContactGroup> listTreeByCustomerId(Long customerId);

    /**
     * 添加分组
     * @param addDTO 新增参数
     * @param customerId 客户Id
     */
    void add(SmsRegisterCustomContactGroupAddDTO addDTO, Long customerId);

    /**
     * 修改分组
     * @param updateDTO 修改参数
     */
    void update(SmsRegisterCustomContactGroupUpdateDTO updateDTO);

    /**
     * 删除分组
     * @param ids 主键数组
     * @param deleteType 删除类型：group-仅删除组，all-删除组和全部联系人
     */
    void delete(Long[] ids, String deleteType);
}
