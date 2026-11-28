package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysCategoryAddDTO;
import com.shumi365.digital.system.domain.dto.SysCategoryUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysCategory;
import com.shumi365.digital.system.domain.query.SysCategoryPageQuery;
import com.shumi365.digital.system.domain.vo.SysCategoryVo;
import com.shumi365.digital.system.mapper.SysCategoryMapper;
import com.shumi365.digital.system.service.ISysCategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 分类接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysCategoryServiceImpl extends BaseServiceImpl<SysCategoryMapper, SysCategory> implements ISysCategoryService {

    @Override
    public PageVo<SysCategoryVo> listByPage(SysCategoryPageQuery pageQuery) {
        Page<SysCategory> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        List<SysCategoryVo> records = BeanUtil.copyToList(page.getRecords(), SysCategoryVo.class);
        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public List<SysCategoryVo> listAll() {
        List<SysCategory> list = list(new LambdaQueryWrapper<SysCategory>().orderByAsc(SysCategory::getSortNum));

        return BeanUtil.copyToList(list, SysCategoryVo.class);
    }

    @Override
    public SysCategoryVo selectById(Long id) {
        return BeanUtil.copyProperties(getById(id), SysCategoryVo.class);
    }

    @Override
    public String selectValueById(Long id) {
        SysCategory sysCategory = getById(id);
        return null==sysCategory?"":sysCategory.getName();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysCategory(SysCategoryAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();
        // 检测是否唯一
        checkNameUnique(null, addDTO.getName());

        if (null == addDTO.getSortNum()) {
            addDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(null, addDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysCategory::getSortNum, addDTO.getSortNum()).update();
            }
        }

        SysCategory sysCategory = BeanUtil.toBean(addDTO, SysCategory.class);
        save(sysCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysCategory(SysCategoryUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SysCategory sysCategoryEntity = getById(id);
        if (null == sysCategoryEntity) {
            throw new MyException("分类不存在,id:{}", id);
        }

        // 检测是否唯一
        checkNameUnique(id, updateDTO.getName());

        if (null == updateDTO.getSortNum()) {
            updateDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(id, updateDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysCategory::getSortNum, updateDTO.getSortNum()).update();
            }
        }

        BeanUtil.copyProperties(updateDTO, sysCategoryEntity, "id");

        updateById(sysCategoryEntity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysCategoryByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysCategory sysCategoryEntity = getById(id);
            if (null != sysCategoryEntity) {
                baseMapper.deleteById(id);
                lambdaUpdate().setSql("sort_num=sort_num-1").gt(SysCategory::getSortNum, sysCategoryEntity.getSortNum()).update();
            }
        }
    }

    @Override
    public boolean existsSortNum(Long id, int sortNum) {
        return baseMapper.exists(new LambdaQueryWrapper<SysCategory>().eq(SysCategory::getSortNum, sortNum).ne(null != id, SysCategory::getId, id));
    }

    @Override
    public int selectMaxSortNum() {
        return baseMapper.selectMaxSortNum();
    }

    @Override
    public void checkNameUnique(Long id, String name) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysCategory>().eq(SysCategory::getName, name).ne(null != id, SysCategory::getId, id));
        if (exists) {
            throw new MyException("分类名称已存在:{}", name);
        }
    }
}