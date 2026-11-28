package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.entity.SysLogOperate;
import com.shumi365.digital.system.domain.query.SysLogOperatePageQuery;
import com.shumi365.digital.system.domain.vo.SysLogOperateVo;
import com.shumi365.digital.system.mapper.SysLogOperateMapper;
import com.shumi365.digital.system.service.ISysLogOperateService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 操作日志接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysLogOperateServiceImpl extends BaseServiceImpl<SysLogOperateMapper, SysLogOperate> implements ISysLogOperateService {

    @Override
    public PageVo<SysLogOperateVo> listByPage(SysLogOperatePageQuery sysLogOperatePageQuery) {
        Page<SysLogOperate> page = this.page(sysLogOperatePageQuery.toPage(), sysLogOperatePageQuery.toLambdaQueryWrapper());
        List<SysLogOperateVo> records = BeanUtil.copyToList(page.getRecords(), SysLogOperateVo.class);
        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public SysLogOperateVo selectByLogOperateId(Long logOperateId){
        return BeanUtil.copyProperties(baseMapper.selectById(logOperateId), SysLogOperateVo.class);
    }
}
