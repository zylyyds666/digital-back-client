package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusSubmitAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusSubmitUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusSubmit;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsStatusSubmitPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsStatusSubmitMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsStatusSubmitService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 短信提交状态码接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsStatusSubmitServiceImpl extends BaseServiceImpl<SmsStatusSubmitMapper, SmsStatusSubmit> implements ISmsStatusSubmitService {

    @Override
    public PageVo<SmsStatusSubmit> listByPage(SmsStatusSubmitPageQuery pageQuery) {
        Page<SmsStatusSubmit> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsStatusSubmit(SmsStatusSubmitAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsStatusSubmit smsStatusSubmit = BeanUtil.toBean(addDTO, SmsStatusSubmit.class);

        save(smsStatusSubmit);
    }

    @Override
    public void updateSmsStatusSubmit(SmsStatusSubmitUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsStatusSubmit smsStatusSubmit = getById(id);
        if (null == smsStatusSubmit) {
            throw new MyException("数据不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsStatusSubmit, "id");

        updateById(smsStatusSubmit);
    }

    @Override
    public void deleteSmsStatusSubmitByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsStatusSubmit smsStatusSubmit = getById(id);
            if (null != smsStatusSubmit) {
                baseMapper.deleteById(id);
            }
        }
    }
}