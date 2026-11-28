package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusCategoryAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusCategoryUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusCategory;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsStatusCategoryPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsStatusCategoryMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsStatusCategoryService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 短信状态码分类接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsStatusCategoryServiceImpl extends BaseServiceImpl<SmsStatusCategoryMapper, SmsStatusCategory> implements ISmsStatusCategoryService {

    @Override
    public PageVo<SmsStatusCategory> listByPage(SmsStatusCategoryPageQuery pageQuery) {
        Page<SmsStatusCategory> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsStatusCategory(SmsStatusCategoryAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsStatusCategory smsStatusCategory = BeanUtil.toBean(addDTO, SmsStatusCategory.class);

        save(smsStatusCategory);
    }

    @Override
    public void updateSmsStatusCategory(SmsStatusCategoryUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsStatusCategory smsStatusCategory = getById(id);
        if (null == smsStatusCategory) {
            throw new MyException("数据不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsStatusCategory, "id");

        updateById(smsStatusCategory);
    }

    @Override
    public void deleteSmsStatusCategoryByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsStatusCategory smsStatusCategory = getById(id);
            if (null != smsStatusCategory) {
                baseMapper.deleteById(id);
            }
        }
    }

    @Override
    public void checkCategoryCodeExists(String categoryCode) {
        if (StrUtil.isBlank(categoryCode)) {
            throw new MyException("分类错误码不存在");
        }

        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SmsStatusCategory>().eq(SmsStatusCategory::getCode, categoryCode));
        if (!exists) {
            throw new MyException("分类错误码不存在,categoryCode:{}", categoryCode);
        }
    }
}