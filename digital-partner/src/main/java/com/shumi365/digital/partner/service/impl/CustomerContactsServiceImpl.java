package com.shumi365.digital.partner.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.partner.domain.dto.CustomerContactsAddDTO;
import com.shumi365.digital.partner.domain.dto.CustomerContactsUpdateDTO;
import com.shumi365.digital.partner.domain.entity.CustomerContacts;
import com.shumi365.digital.partner.domain.query.CustomerContactsPageQuery;
import com.shumi365.digital.partner.mapper.CustomerContactsMapper;
import com.shumi365.digital.partner.service.ICustomerContactsService;
import com.shumi365.digital.partner.service.ICustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 客户联系人接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerContactsServiceImpl extends BaseServiceImpl<CustomerContactsMapper, CustomerContacts> implements ICustomerContactsService {

    private final ICustomerService customerService;

    @Override
    public PageVo<CustomerContacts> listByPage(CustomerContactsPageQuery pageQuery) {
        Page<CustomerContacts> page = baseMapper.selectPage(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public CustomerContacts selectById(Long id) {
        return baseMapper.selectById(id);
    }

    @Override
    public void addCustomerContacts(CustomerContactsAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        customerService.checkCustomerExists(addDTO.getCustomerId());

        CustomerContacts CustomerContacts = BeanUtil.toBean(addDTO, CustomerContacts.class);

        baseMapper.insert(CustomerContacts);
    }

    @Override
    public void updateCustomerContacts(CustomerContactsUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        CustomerContacts CustomerContacts = getById(updateDTO.getId());
        if (null == CustomerContacts) {
            throw new MyException("联系人不存在");
        }

        CustomerContacts.setContact(updateDTO.getContact());
        CustomerContacts.setMobile(updateDTO.getMobile());
        CustomerContacts.setEmail(updateDTO.getEmail());

        baseMapper.updateById(CustomerContacts);
    }

    @Override
    public void deleteCustomerContactsByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }

        for (Long id : ids) {
            CustomerContacts CustomerContacts = getById(id);
            if (null != CustomerContacts) {
                removeById(id);
            }
        }
    }
}