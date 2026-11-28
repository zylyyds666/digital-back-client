package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysUser;

import java.util.List;

/**
 * 用户Mapper
 * @author qun
 */
public interface SysUserMapper extends BaseMapperPlus<SysUser> {

    /**
     * 通过用户名模糊搜索
     * @param key
     * @param status
     * @return
     */
    List<SysUser> findByUsernameLikeAndStatus(String key, Integer status);
}
