package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.system.domain.entity.SysUserPartner;

/**
 * 用户合作伙伴service
 */
public interface ISysUserPartnerService extends BaseService<SysUserPartner> {
    /**
     * 根据用户id获取
     * @param userId
     * @return
     */
    SysUserPartner selectByUserId(Long userId);
}
