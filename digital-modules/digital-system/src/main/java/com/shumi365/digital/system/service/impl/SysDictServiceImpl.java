package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.ChainWrappers;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysDictAddDTO;
import com.shumi365.digital.system.domain.dto.SysDictUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysDict;
import com.shumi365.digital.system.domain.entity.SysDictData;
import com.shumi365.digital.system.domain.query.SysDictPageQuery;
import com.shumi365.digital.system.domain.vo.SysDictVo;
import com.shumi365.digital.system.mapper.SysDictDataMapper;
import com.shumi365.digital.system.mapper.SysDictMapper;
import com.shumi365.digital.system.service.ISysDictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 字典接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysDictServiceImpl extends BaseServiceImpl<SysDictMapper, SysDict> implements ISysDictService {

    @Autowired(required = false)
    private SysDictDataMapper sysDictDataMapper;

    @Override
    public PageVo<SysDictVo> listByPage(SysDictPageQuery sysDictPageQuery) {
        Page<SysDict> page = page(sysDictPageQuery.toPage(), sysDictPageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(BeanUtil.copyToList(page.getRecords(), SysDictVo.class), page.getTotal());
    }

    @Override
    public SysDictVo selectByDictId(Long dictId) {
        return BeanUtil.copyProperties(baseMapper.selectById(dictId), SysDictVo.class);
    }

    @Override
    public SysDictVo selectByDictType(String dictType) {
        return BeanUtil.copyProperties(baseMapper.selectByDictType(dictType), SysDictVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysDict(SysDictAddDTO sysDictAddDTO) {
        if (null == sysDictAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysDictAddDTO.validate();
        // 检测参数健是否唯一
        checkDictTypeUnique(null, sysDictAddDTO.getDictType());
        if (null == sysDictAddDTO.getSortNum()) {
            sysDictAddDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(null, sysDictAddDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysDict::getSortNum, sysDictAddDTO.getSortNum()).update();
            }
        }

        SysDict sysDict = BeanUtil.toBean(sysDictAddDTO, SysDict.class);
        save(sysDict);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysDict(SysDictUpdateDTO sysDictUpdateDTO) {
        if (null == sysDictUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysDictUpdateDTO.validate();
        Long id = sysDictUpdateDTO.getId();
        // 检测参数健是否唯一
        checkDictTypeUnique(id, sysDictUpdateDTO.getDictType());
        if (null == sysDictUpdateDTO.getSortNum()) {
            sysDictUpdateDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(id, sysDictUpdateDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysDict::getSortNum, sysDictUpdateDTO.getSortNum()).update();
            }
        }

        SysDict sysDict = getById(id);
        if (null == sysDict) {
            throw new MyException("字典类型不存在,id:{}", id);
        }
        String dictTypeOld = sysDict.getDictType();
        if (!sysDictUpdateDTO.getDictType().equals(dictTypeOld)) {
            // 更改了字典类型，需要同步更新字典数据
            ChainWrappers.lambdaUpdateChain(sysDictDataMapper).set(SysDictData::getDictType, sysDictUpdateDTO.getDictType())
                    .eq(SysDictData::getDictId, id)
                    .eq(SysDictData::getDictType, dictTypeOld)
                    .update();
        }

        BeanUtil.copyProperties(sysDictUpdateDTO, sysDict, "id");

        updateById(sysDict);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysDictByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysDict dict = getById(id);
            if (null != dict) {
                baseMapper.deleteById(id);
                lambdaUpdate().setSql("sort_num=sort_num-1").gt(SysDict::getSortNum, dict.getSortNum()).update();
                sysDictDataMapper.delete(new LambdaQueryWrapper<SysDictData>().eq(SysDictData::getDictType, dict.getDictType()));
            }
        }
    }

    @Override
    public boolean existsSortNum(Long id, int sortNum) {
        return baseMapper.exists(new LambdaQueryWrapper<SysDict>().eq(SysDict::getSortNum, sortNum).ne(null != id, SysDict::getId, id));
    }

    @Override
    public int selectMaxSortNum() {
        return baseMapper.selectMaxSortNum();
    }

    @Override
    public void checkDictTypeUnique(Long id, String dictType) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysDict>().eq(SysDict::getDictType, dictType).ne(null != id, SysDict::getId, id));
        if (exists) {
            throw new MyException("字典类型已存在:{}", dictType);
        }
    }
}