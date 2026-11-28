package com.shumi365.digital.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.mapper.SysUserPartnerMapper;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 用户合作伙伴接口实现
 */
@Slf4j
@Service
public class SysUserPartnerServiceImpl extends BaseServiceImpl<SysUserPartnerMapper, SysUserPartner> implements ISysUserPartnerService {

    @Override
    public SysUserPartner selectByUserId(Long userId) {
        if (null == userId) {
            return null;
        }
        return baseMapper.selectOne(new LambdaQueryWrapper<SysUserPartner>()
                .eq(SysUserPartner::getUserId, userId).orderByDesc(SysUserPartner::getCreateTime).last("LIMIT 1"));
    }
}
