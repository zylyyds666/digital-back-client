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
import com.shumi365.digital.system.domain.dto.SysLabelAddDTO;
import com.shumi365.digital.system.domain.dto.SysLabelUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysLabel;
import com.shumi365.digital.system.domain.query.SysLabelPageQuery;
import com.shumi365.digital.system.domain.vo.SysLabelVo;
import com.shumi365.digital.system.mapper.SysLabelMapper;
import com.shumi365.digital.system.service.ISysLabelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 标签接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysLabelServiceImpl extends BaseServiceImpl<SysLabelMapper, SysLabel> implements ISysLabelService {

    @Override
    public PageVo<SysLabelVo> listByPage(SysLabelPageQuery sysLabelPageQuery) {
        Page<SysLabel> page = this.page(sysLabelPageQuery.toPage(), sysLabelPageQuery.toLambdaQueryWrapper());
        List<SysLabelVo> records = BeanUtil.copyToList(page.getRecords(), SysLabelVo.class);
        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public SysLabelVo selectLabelById(Long labelId) {
        return BeanUtil.copyProperties(baseMapper.selectById(labelId), SysLabelVo.class);
    }

    @Override
    public List<SysLabelVo> selectList() {
        return BeanUtil.copyToList(list(new LambdaQueryWrapper<SysLabel>().orderByAsc(SysLabel::getSortNum).orderByAsc(SysLabel::getCreateTime)), SysLabelVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysLabel(SysLabelAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();
        // 检测是否唯一
        checkLabelUnique(null, addDTO.getLabel());
        if (null == addDTO.getSortNum()) {
            addDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(null, addDTO.getSortNum());
            if (exists) {
                this.lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysLabel::getSortNum, addDTO.getSortNum()).update();
            }
        }

        SysLabel sysLabel = BeanUtil.toBean(addDTO, SysLabel.class);
        this.save(sysLabel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysLabel(SysLabelUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();
        // 检测是否唯一
        checkLabelUnique(id, updateDTO.getLabel());

        if (null == updateDTO.getSortNum()) {
            updateDTO.setSortNum(selectMaxSortNum() + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(id, updateDTO.getSortNum());
            if (exists) {
                this.lambdaUpdate().setSql("sort_num=sort_num+1").ge(SysLabel::getSortNum, updateDTO.getSortNum()).update();
            }
        }

        SysLabel sysLabel = this.getById(id);
        if (null == sysLabel) {
            throw new MyException("标签不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, sysLabel, "id");

        this.updateById(sysLabel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysLabelByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long labelId : ids) {
            SysLabel sysLabel = this.getById(labelId);
            if (null != sysLabel) {
                baseMapper.deleteById(labelId);
            }
        }
    }

    @Override
    public boolean existsSortNum(Long id, int sortNum) {
        return baseMapper.exists(new LambdaQueryWrapper<SysLabel>().eq(SysLabel::getSortNum, sortNum).ne(null != id, SysLabel::getId, id));
    }

    @Override
    public int selectMaxSortNum() {
        return baseMapper.selectMaxSortNum();
    }

    @Override
    public void checkLabelUnique(Long id, String label) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysLabel>().eq(SysLabel::getLabel, label).ne(null != id, SysLabel::getId, id));
        if (exists) {
            throw new MyException("标签已存在:{}", label);
        }
    }
}
