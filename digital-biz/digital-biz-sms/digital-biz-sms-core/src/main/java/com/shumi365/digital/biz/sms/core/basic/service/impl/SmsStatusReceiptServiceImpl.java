package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusReceiptAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusReceiptUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusReceipt;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsStatusReceiptPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsStatusReceiptMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsStatusCategoryService;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsStatusReceiptService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 短信回执状态码接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsStatusReceiptServiceImpl extends BaseServiceImpl<SmsStatusReceiptMapper, SmsStatusReceipt> implements ISmsStatusReceiptService {

    private final ISmsStatusCategoryService smsStatusCategoryService;

    @Override
    public PageVo<SmsStatusReceipt> listByPage(SmsStatusReceiptPageQuery pageQuery) {
        Page<SmsStatusReceipt> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsStatusReceipt(SmsStatusReceiptAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        if (StringUtils.isNotBlank(addDTO.getCategoryCode())) {
            smsStatusCategoryService.checkCategoryCodeExists(addDTO.getCategoryCode());
        }

        SmsStatusReceipt smsStatusReceipt = BeanUtil.toBean(addDTO, SmsStatusReceipt.class);

        save(smsStatusReceipt);
    }

    @Override
    public void updateSmsStatusReceipt(SmsStatusReceiptUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        Long id = updateDTO.getId();
        SmsStatusReceipt smsStatusReceipt = getById(id);
        if (null == smsStatusReceipt) {
            throw new MyException("数据不存在,id:{}", id);
        }

        if (StringUtils.isNotBlank(updateDTO.getCategoryCode())) {
            smsStatusCategoryService.checkCategoryCodeExists(updateDTO.getCategoryCode());
        }

        BeanUtil.copyProperties(updateDTO, smsStatusReceipt, "id");

        updateById(smsStatusReceipt);
    }

    @Override
    public void deleteSmsStatusReceiptByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsStatusReceipt smsStatusReceipt = getById(id);
            if (null != smsStatusReceipt) {
                baseMapper.deleteById(id);
            }
        }
    }


}