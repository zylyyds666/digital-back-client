package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileBlackUnsubscribeAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileBlackUnsubscribeUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileBlackUnsubscribe;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileBlackUnsubscribePageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsMobileBlackUnsubscribeMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsMobileBlackUnsubscribeService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 退订黑名单接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsMobileBlackUnsubscribeServiceImpl extends BaseServiceImpl<SmsMobileBlackUnsubscribeMapper, SmsMobileBlackUnsubscribe> implements ISmsMobileBlackUnsubscribeService {

    @Override
    public PageVo<SmsMobileBlackUnsubscribe> listByPage(SmsMobileBlackUnsubscribePageQuery pageQuery) {
        Page<SmsMobileBlackUnsubscribe> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsMobileBlackUnsubscribe(SmsMobileBlackUnsubscribeAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsMobileBlackUnsubscribe smsMobileBlackUnsubscribe = BeanUtil.toBean(addDTO, SmsMobileBlackUnsubscribe.class);

        save(smsMobileBlackUnsubscribe);
    }

    @Override
    public void updateSmsMobileBlackUnsubscribe(SmsMobileBlackUnsubscribeUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsMobileBlackUnsubscribe smsMobileBlackUnsubscribe = getById(id);
        if (null == smsMobileBlackUnsubscribe) {
            throw new MyException("黑名单不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsMobileBlackUnsubscribe, "id");

        updateById(smsMobileBlackUnsubscribe);
    }

    @Override
    public void deleteSmsMobileBlackUnsubscribeByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsMobileBlackUnsubscribe smsMobileBlackUnsubscribe = getById(id);
            if (null != smsMobileBlackUnsubscribe) {
                baseMapper.deleteById(id);
            }
        }
    }
}