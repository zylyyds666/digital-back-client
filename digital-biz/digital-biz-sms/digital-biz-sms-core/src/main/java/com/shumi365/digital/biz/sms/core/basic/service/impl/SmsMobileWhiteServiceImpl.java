package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileWhiteAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileWhiteUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileWhite;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileWhitePageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsMobileWhiteMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsMobileWhiteService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 白名单接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsMobileWhiteServiceImpl extends BaseServiceImpl<SmsMobileWhiteMapper, SmsMobileWhite> implements ISmsMobileWhiteService {

    @Override
    public PageVo<SmsMobileWhite> listByPage(SmsMobileWhitePageQuery pageQuery) {
        Page<SmsMobileWhite> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsMobileWhite(SmsMobileWhiteAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsMobileWhite smsMobileWhite = BeanUtil.toBean(addDTO, SmsMobileWhite.class);

        save(smsMobileWhite);
    }

    @Override
    public void updateSmsMobileWhite(SmsMobileWhiteUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsMobileWhite smsMobileWhite = getById(id);
        if (null == smsMobileWhite) {
            throw new MyException("白名单不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsMobileWhite, "id");

        updateById(smsMobileWhite);
    }

    @Override
    public void deleteSmsMobileWhiteByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsMobileWhite smsMobileWhite = getById(id);
            if (null != smsMobileWhite) {
                baseMapper.deleteById(id);
            }
        }
    }
}