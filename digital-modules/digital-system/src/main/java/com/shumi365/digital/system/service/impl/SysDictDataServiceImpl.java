package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.DictEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysDictDataAddDTO;
import com.shumi365.digital.system.domain.dto.SysDictDataUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysDict;
import com.shumi365.digital.system.domain.entity.SysDictData;
import com.shumi365.digital.system.domain.query.SysDictDataPageQuery;
import com.shumi365.digital.system.domain.vo.SysDictDataVo;
import com.shumi365.digital.system.mapper.SysDictDataMapper;
import com.shumi365.digital.system.mapper.SysDictMapper;
import com.shumi365.digital.system.service.ISysDictDataService;
import com.shumi365.digital.system.vo.DictDataVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 字典数据接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysDictDataServiceImpl extends BaseServiceImpl<SysDictDataMapper, SysDictData>  implements ISysDictDataService {

    @Autowired(required = false)
    private SysDictMapper sysDictMapper;

    @Override
    public PageVo<SysDictDataVo> listByPage(SysDictDataPageQuery sysDictDataPageQuery) {
        Page<SysDictData> page = page(sysDictDataPageQuery.toPage(), sysDictDataPageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(BeanUtil.copyToList(page.getRecords(), SysDictDataVo.class), page.getTotal());
    }

    @Override
    public SysDictDataVo selectByDictDataId(Long dictDataId) {
        return BeanUtil.copyProperties(getById(dictDataId), SysDictDataVo.class);
    }

    @Override
    public SysDictDataVo selectByDictTypeAndDictValue(String dictType, String dictValue) {
        if (StrUtil.isBlank(dictType) || StrUtil.isBlank(dictValue)) {
            return null;
        }

        return BeanUtil.copyProperties(getOne(new LambdaQueryWrapper<SysDictData>()
                .eq(SysDictData::getDictType, dictType)
                .eq(SysDictData::getDictValue, dictValue), false), SysDictDataVo.class);
    }

    @Override
    public String selectValueByDictTypeAndDictValue(String dictType, String dictValue) {
        if (StrUtil.isBlank(dictType) || StrUtil.isBlank(dictValue)) {
            return StrUtil.EMPTY;
        }
        SysDictDataVo entity = selectByDictTypeAndDictValue(dictType, dictValue);


        return null==entity?StrUtil.EMPTY:entity.getDictLabel();
    }

    @Override
    public List<SysDictDataVo> selectListByDictType(String dictType) {
        return BeanUtil.copyToList(baseMapper.selectListByDictType(dictType), SysDictDataVo.class);
    }

    @Override
    public List<DictDataVo> selectListVoByDictType(String dictType) {
        return BeanUtil.copyToList(baseMapper.selectListByDictType(dictType), DictDataVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysDictData(SysDictDataAddDTO sysDictDataAddDTO) {
        if (null == sysDictDataAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysDictDataAddDTO.validate();

        String dictType = sysDictDataAddDTO.getDictType();
        SysDict dict = sysDictMapper.selectByDictType(dictType);
        if (null == dict) {
            throw new MyException("字典类型不存在,字典类型:{}", dictType);
        }

        // 检测参数是否唯一
        checkDictLabelUnique(null, dictType, sysDictDataAddDTO.getDictLabel());
        checkDictValueUnique(null, dictType, sysDictDataAddDTO.getDictValue());
        if (null == sysDictDataAddDTO.getSortNum()) {
            sysDictDataAddDTO.setSortNum(selectMaxSortNumByDictType(dictType) + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(null, dictType, sysDictDataAddDTO.getSortNum());
            if (exists) {
                this.lambdaUpdate().setSql("sort_num=sort_num+1").eq(SysDictData::getDictType, dictType).ge(SysDictData::getSortNum, sysDictDataAddDTO.getSortNum()).update();
            }
        }

        SysDictData sysDictData = BeanUtil.toBean(sysDictDataAddDTO, SysDictData.class);
        sysDictData.setDictId(dict.getId());

        save(sysDictData);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysDictData(SysDictDataUpdateDTO sysDictDataUpdateDTO) {
        if (null == sysDictDataUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysDictDataUpdateDTO.validate();
        Long id = sysDictDataUpdateDTO.getId();

        SysDictData sysDictData = getById(id);
        if (null == sysDictData) {
            throw new MyException("字典数据不存在,id:{}", id);
        }
        String dictType = sysDictData.getDictType();

        // 检测参数健是否唯一
        checkDictLabelUnique(id, dictType, sysDictDataUpdateDTO.getDictLabel());
        checkDictValueUnique(id, dictType, sysDictDataUpdateDTO.getDictValue());

        if (null == sysDictDataUpdateDTO.getSortNum()) {
            sysDictDataUpdateDTO.setSortNum(selectMaxSortNumByDictType(dictType) + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(id, dictType, sysDictDataUpdateDTO.getSortNum());
            if (exists) {
                lambdaUpdate().setSql("sort_num=sort_num+1").eq(SysDictData::getDictType, dictType).ge(SysDictData::getSortNum, sysDictDataUpdateDTO.getSortNum()).update();
            }
        }

        BeanUtil.copyProperties(sysDictDataUpdateDTO, sysDictData, "id");

        updateById(sysDictData);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByDictType(String dictType) {
        baseMapper.delete(new LambdaQueryWrapper<SysDictData>().eq(SysDictData::getDictType, dictType));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysDictByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysDictData dictData = this.getById(id);
            if (null != dictData) {
                removeById(id);
                lambdaUpdate().setSql("sort_num=sort_num-1").eq(SysDictData::getDictType, dictData.getDictType()).gt(SysDictData::getSortNum, dictData.getSortNum()).update();
            }
        }
    }

    @Override
    public boolean existsSortNum(Long id, String dictType, int sortNum) {
        return baseMapper.exists(new LambdaQueryWrapper<SysDictData>().eq(SysDictData::getDictType, dictType).eq(SysDictData::getSortNum, sortNum).ne(null != id, SysDictData::getId, id));
    }

    @Override
    public int selectMaxSortNumByDictType(String dictType) {
        return baseMapper.selectMaxSortNumByDictType(dictType);
    }

    @Override
    public boolean existsDictValueByDictType(String dictType, String dictValue) {
       return baseMapper.exists(new LambdaQueryWrapper<SysDictData>().eq(SysDictData::getDictType, dictType).eq(SysDictData::getDictValue, dictValue));
    }

    @Override
    public void checkDictLabelUnique(Long id, String dictType, String dictLabel) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysDictData>().eq(SysDictData::getDictType, dictType).eq(SysDictData::getDictLabel, dictLabel).ne(null != id, SysDictData::getId, id));
        if (exists) {
            throw new MyException("字典标签已存在,dictType:{},dictLabel:{}", dictType, dictLabel);
        }
    }

    @Override
    public void checkDictValueUnique(Long id, String dictType, String dictValue) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysDictData>().eq(SysDictData::getDictType, dictType).eq(SysDictData::getDictValue, dictValue).ne(null != id, SysDictData::getId, id));
        if (exists) {
            throw new MyException("字典键值已存在,dictType:{},dictValue:{}", dictType, dictValue);
        }
    }
}
