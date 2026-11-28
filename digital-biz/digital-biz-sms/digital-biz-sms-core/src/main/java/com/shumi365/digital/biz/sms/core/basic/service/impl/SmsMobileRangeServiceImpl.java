package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileRangeAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileRange;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileRangePageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsMobileRangeMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsMobileRangeService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 号段接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsMobileRangeServiceImpl extends BaseServiceImpl<SmsMobileRangeMapper, SmsMobileRange> implements ISmsMobileRangeService {

    @Override
    public PageVo<SmsMobileRange> listByPage(SmsMobileRangePageQuery pageQuery) {
        Page<SmsMobileRange> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsMobileRange(SmsMobileRangeAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsMobileRange smsMobileRange = BeanUtil.toBean(addDTO, SmsMobileRange.class);

        save(smsMobileRange);
    }

    @Override
    public void deleteSmsMobileRangeByIds(String[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (String id : ids) {
            SmsMobileRange smsMobileRange = getById(id);
            if (null != smsMobileRange) {
                baseMapper.deleteById(id);
            }
        }
    }
}