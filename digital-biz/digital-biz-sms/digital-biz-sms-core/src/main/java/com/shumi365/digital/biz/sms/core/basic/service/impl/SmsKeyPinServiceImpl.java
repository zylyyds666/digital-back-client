package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeyPinAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeyPinUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeyPin;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsKeyPinPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsKeyPinMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsKeyPinService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 验证码接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsKeyPinServiceImpl extends BaseServiceImpl<SmsKeyPinMapper, SmsKeyPin> implements ISmsKeyPinService {

    @Override
    public PageVo<SmsKeyPin> listByPage(SmsKeyPinPageQuery pageQuery) {
        Page<SmsKeyPin> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsKeyPin(SmsKeyPinAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsKeyPin smsKeyPin = BeanUtil.toBean(addDTO, SmsKeyPin.class);

        save(smsKeyPin);
    }

    @Override
    public void updateSmsKeyPin(SmsKeyPinUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsKeyPin smsKeyPin = getById(id);
        if (null == smsKeyPin) {
            throw new MyException("验证码不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsKeyPin, "id");

        updateById(smsKeyPin);
    }

    @Override
    public void deleteSmsKeyPinByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsKeyPin smsKeyPin = getById(id);
            if (null != smsKeyPin) {
                baseMapper.deleteById(id);
            }
        }
    }
}