package com.shumi365.digital.partner.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.partner.domain.dto.SupplierContactsAddDTO;
import com.shumi365.digital.partner.domain.dto.SupplierContactsUpdateDTO;
import com.shumi365.digital.partner.domain.entity.SupplierContacts;
import com.shumi365.digital.partner.domain.query.SupplierContactsPageQuery;
import com.shumi365.digital.partner.mapper.SupplierContactsMapper;
import com.shumi365.digital.partner.service.ISupplierContactsService;
import com.shumi365.digital.partner.service.ISupplierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 供应商联系人接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SupplierContactsServiceImpl extends BaseServiceImpl<SupplierContactsMapper, SupplierContacts> implements ISupplierContactsService {

    private final ISupplierService supplierService;

    @Override
    public PageVo<SupplierContacts> listByPage(SupplierContactsPageQuery pageQuery) {
        Page<SupplierContacts> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SupplierContacts selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addSupplierContacts(SupplierContactsAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        supplierService.checkSupplierExists(addDTO.getSupplierId());

        SupplierContacts SupplierContacts = BeanUtil.toBean(addDTO, SupplierContacts.class);

        save(SupplierContacts);
    }

    @Override
    public void updateSupplierContacts(SupplierContactsUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        SupplierContacts SupplierContacts = getById(updateDTO.getId());
        if (null == SupplierContacts) {
            throw new MyException("联系人不存在");
        }

        SupplierContacts.setContact(updateDTO.getContact());
        SupplierContacts.setMobile(updateDTO.getMobile());
        SupplierContacts.setEmail(updateDTO.getEmail());

        updateById(SupplierContacts);
    }

    @Override
    public void deleteSupplierContactsByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }

        for (Long id : ids) {
            SupplierContacts SupplierContacts = getById(id);
            if (null != SupplierContacts) {
                removeById(id);
            }
        }
    }
}