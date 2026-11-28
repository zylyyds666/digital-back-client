package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysCountryAddDTO;
import com.shumi365.digital.system.domain.dto.SysCountryUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysCountry;
import com.shumi365.digital.system.domain.query.SysCountryPageQuery;
import com.shumi365.digital.system.mapper.SysCountryMapper;
import com.shumi365.digital.system.service.ISysCountryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 国家（或地区）接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysCountryServiceImpl extends BaseServiceImpl<SysCountryMapper, SysCountry> implements ISysCountryService {

    @Override
    public PageVo<SysCountry> listByPage(SysCountryPageQuery sysCountryPageQuery) {
        Page<SysCountry> page = this.page(sysCountryPageQuery.toPage(), sysCountryPageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SysCountry selectById(Long id) {
        return getById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysCountry(SysCountryAddDTO sysCountryAddDTO) {
        if (null == sysCountryAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysCountryAddDTO.validate();

        SysCountry sysCountry = BeanUtil.toBean(sysCountryAddDTO, SysCountry.class);

        this.save(sysCountry);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysCountry(SysCountryUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SysCountry sysCountry = this.getById(id);
        if (null == sysCountry) {
            throw new MyException("记录不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, sysCountry, "id");

        this.updateById(sysCountry);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysCountryByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysCountry sysCountry = this.getById(id);
            if (null != sysCountry) {
                baseMapper.deleteById(id);
            }
        }
    }
}