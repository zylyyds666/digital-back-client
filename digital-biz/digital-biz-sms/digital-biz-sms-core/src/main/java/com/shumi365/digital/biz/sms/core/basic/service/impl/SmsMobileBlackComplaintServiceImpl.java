package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileBlackComplaintAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileBlackComplaintUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileBlackComplaint;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileBlackComplaintPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.SmsMobileBlackComplaintMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ISmsMobileBlackComplaintService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 投诉黑名单接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsMobileBlackComplaintServiceImpl extends BaseServiceImpl<SmsMobileBlackComplaintMapper, SmsMobileBlackComplaint> implements ISmsMobileBlackComplaintService {

    @Override
    public PageVo<SmsMobileBlackComplaint> listByPage(SmsMobileBlackComplaintPageQuery pageQuery) {
        Page<SmsMobileBlackComplaint> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public void addSmsMobileBlackComplaint(SmsMobileBlackComplaintAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        SmsMobileBlackComplaint smsMobileBlackComplaint = BeanUtil.toBean(addDTO, SmsMobileBlackComplaint.class);

        save(smsMobileBlackComplaint);
    }

    @Override
    public void updateSmsMobileBlackComplaint(SmsMobileBlackComplaintUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        Long id = updateDTO.getId();

        SmsMobileBlackComplaint smsMobileBlackComplaint = getById(id);
        if (null == smsMobileBlackComplaint) {
            throw new MyException("黑名单不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, smsMobileBlackComplaint, "id");

        updateById(smsMobileBlackComplaint);
    }

    @Override
    public void deleteSmsMobileBlackComplaintByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SmsMobileBlackComplaint smsMobileBlackComplaint = getById(id);
            if (null != smsMobileBlackComplaint) {
                baseMapper.deleteById(id);
            }
        }
    }
}