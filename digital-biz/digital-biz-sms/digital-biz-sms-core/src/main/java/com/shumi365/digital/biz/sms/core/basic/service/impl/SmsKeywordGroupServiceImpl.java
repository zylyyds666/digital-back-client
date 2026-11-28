package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeywordGroupAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeywordGroupUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeywordGroup;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsKeywordGroupPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsKeywordGroupMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsKeywordGroupService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 关键字分组接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsKeywordGroupServiceImpl extends BaseServiceImpl<SmsKeywordGroupMapper, SmsKeywordGroup> implements ISmsKeywordGroupService {

    @Override
    public PageVo<SmsKeywordGroup> listByPage(SmsKeywordGroupPageQuery pageQuery) {
        Page<SmsKeywordGroup> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsKeywordGroup selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addSmsKeywordGroup(SmsKeywordGroupAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsKeywordGroup smsKeyWordGroup = BeanUtil.toBean(addDTO, SmsKeywordGroup.class);

        save(smsKeyWordGroup);
    }

    @Override
    public void updateSmsKeywordGroup(SmsKeywordGroupUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsKeywordGroup smsKeyWordGroup = getById(id);
        if (null == smsKeyWordGroup) {
            throw new MyException("分组不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsKeyWordGroup, "id");

        updateById(smsKeyWordGroup);
    }

    @Override
    public void deleteSmsKeywordGroupByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsKeywordGroup smsKeyWordGroup = getById(id);
            if (null != smsKeyWordGroup) {
                baseMapper.deleteById(id);
            }
        }
    }
}