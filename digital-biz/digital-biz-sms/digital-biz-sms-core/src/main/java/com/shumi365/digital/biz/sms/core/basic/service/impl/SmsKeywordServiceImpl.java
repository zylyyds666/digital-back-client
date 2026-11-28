package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeyWordUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeywordAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeyword;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeywordGroup;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsKeywordPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsKeywordMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsKeywordGroupService;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsKeywordService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 关键字接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsKeywordServiceImpl extends BaseServiceImpl<SmsKeywordMapper, SmsKeyword> implements ISmsKeywordService {

    private final ISmsKeywordGroupService smsKeywordGroupService;

    @Override
    public PageVo<SmsKeyword> listByPage(SmsKeywordPageQuery pageQuery) {
        Page<SmsKeyword> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsKeyword(SmsKeywordAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsKeywordGroup smsKeyWordGroup = smsKeywordGroupService.selectById(addDTO.getGroupId());
        if (null == smsKeyWordGroup) {
            throw new MyException("分组不存在");
        }

        SmsKeyword smsKeyWord = BeanUtil.toBean(addDTO, SmsKeyword.class);

        save(smsKeyWord);
    }

    @Override
    public void updateSmsKeyword(SmsKeyWordUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsKeyword smsKeyWord = getById(id);
        if (null == smsKeyWord) {
            throw new MyException("关键字不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsKeyWord, "id");

        updateById(smsKeyWord);
    }

    @Override
    public void deleteSmsKeywordByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsKeyword smsKeyWord = getById(id);
            if (null != smsKeyWord) {
                baseMapper.deleteById(id);
            }
        }
    }
}