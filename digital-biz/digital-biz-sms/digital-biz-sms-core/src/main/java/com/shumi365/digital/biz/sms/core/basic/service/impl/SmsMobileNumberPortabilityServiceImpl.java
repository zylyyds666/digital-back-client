package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileNumberPortabilityAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileNumberPortability;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileNumberPortabilityPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsMobileNumberPortabilityMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsMobileNumberPortabilityService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 携号转网接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsMobileNumberPortabilityServiceImpl extends BaseServiceImpl<SmsMobileNumberPortabilityMapper, SmsMobileNumberPortability> implements ISmsMobileNumberPortabilityService {

    @Override
    public PageVo<SmsMobileNumberPortability> listByPage(SmsMobileNumberPortabilityPageQuery pageQuery) {
        Page<SmsMobileNumberPortability> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsMobileNumberPortability(SmsMobileNumberPortabilityAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsMobileNumberPortability smsMobileNumberPortability = BeanUtil.toBean(addDTO, SmsMobileNumberPortability.class);

        save(smsMobileNumberPortability);
    }

    @Override
    public void deleteSmsMobileNumberPortabilityByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsMobileNumberPortability smsMobileNumberPortability = getById(id);
            if (null != smsMobileNumberPortability) {
                baseMapper.deleteById(id);
            }
        }
    }
}