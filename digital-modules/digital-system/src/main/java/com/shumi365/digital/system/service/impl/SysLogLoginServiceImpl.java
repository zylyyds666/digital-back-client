package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.entity.SysLogLogin;
import com.shumi365.digital.system.domain.query.SysLogLoginPageQuery;
import com.shumi365.digital.system.domain.vo.SysLogLoginVo;
import com.shumi365.digital.system.mapper.SysLogLoginMapper;
import com.shumi365.digital.system.service.ISysLogLoginService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 登录日志接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysLogLoginServiceImpl extends BaseServiceImpl<SysLogLoginMapper, SysLogLogin> implements ISysLogLoginService {

    @Override
    public PageVo<SysLogLoginVo> listByPage(SysLogLoginPageQuery sysLogLoginPageQuery) {
        Page<SysLogLogin> page = this.page(sysLogLoginPageQuery.toPage(), sysLogLoginPageQuery.toLambdaQueryWrapper());
        List<SysLogLoginVo> records = BeanUtil.copyToList(page.getRecords(), SysLogLoginVo.class);
        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public SysLogLoginVo selectByLogLoginId(Long logLoginId){
        return BeanUtil.copyProperties(baseMapper.selectById(logLoginId), SysLogLoginVo.class);
    }
}
