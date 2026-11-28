package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileAttributionAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileAttribution;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileAttributionPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsMobileAttributionMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsMobileAttributionService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 号码归属地接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsMobileAttributionServiceImpl extends BaseServiceImpl<SmsMobileAttributionMapper, SmsMobileAttribution> implements ISmsMobileAttributionService {

    @Override
    public PageVo<SmsMobileAttribution> listByPage(SmsMobileAttributionPageQuery pageQuery) {
        Page<SmsMobileAttribution> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsMobileAttribution(SmsMobileAttributionAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsMobileAttribution smsMobileAttribution = BeanUtil.toBean(addDTO, SmsMobileAttribution.class);

        save(smsMobileAttribution);
    }

    @Override
    public void deleteSmsMobileAttributionByIds(String[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (String id : ids) {
            SmsMobileAttribution smsMobileAttribution = getById(id);
            if (null != smsMobileAttribution) {
                baseMapper.deleteById(id);
            }
        }
    }
}