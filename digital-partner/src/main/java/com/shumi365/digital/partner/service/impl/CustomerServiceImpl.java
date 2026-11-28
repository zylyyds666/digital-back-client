package com.shumi365.digital.partner.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.partner.domain.dto.CustomerAddDTO;
import com.shumi365.digital.partner.domain.dto.CustomerUpdateDTO;
import com.shumi365.digital.partner.domain.entity.Customer;
import com.shumi365.digital.partner.domain.query.CustomerPageQuery;
import com.shumi365.digital.partner.mapper.CustomerMapper;
import com.shumi365.digital.partner.service.ICustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
 * 客户接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl extends BaseServiceImpl<CustomerMapper, Customer> implements ICustomerService {

    @Override
    public PageVo<Customer> listByPage(CustomerPageQuery pageQuery) {
        Page<Customer> page = baseMapper.selectPage(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public Customer selectById(Long id) {
        return baseMapper.selectById(id);
    }

    @Override
    public String selectCustomerNameById(Long id) {
        Customer Customer = selectById(id);

        return null == Customer ? "" : Customer.getCustomerName();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addCustomer(CustomerAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        Customer Customer = BeanUtil.toBean(addDTO, Customer.class);
        save(Customer);
    }

    @Override
    public void updateCustomer(CustomerUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        Long id = updateDTO.getId();
        Customer Customer = getById(id);
        if (null == Customer) {
            throw new MyException("数据不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, Customer, "id");

        updateById(Customer);
    }

    @Override
    public void enableCustomer(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }

        Customer Customer = getById(id);
        if (null == Customer) {
            throw new MyException("数据不存在");
        }

        if (0 == Customer.getStatus()) {
            throw new MyException("状态为未审核，不能操作");
        }

        if (2 == Customer.getStatus()) {
            Customer.setStatus(1);
            updateById(Customer);
        }
    }

    @Override
    public void disableCustomer(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("客户Id不能为空");
        }

        Customer Customer = getById(id);
        if (null == Customer) {
            throw new MyException("数据不存在");
        }

        if (0 == Customer.getStatus()) {
            throw new MyException("状态为未审核，不能操作");
        }

        if (1 == Customer.getStatus()) {
            Customer.setStatus(2);
            updateById(Customer);
        }
    }

    @Override
    public void deleteCustomerByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            Customer Customer = getById(id);
            if (null != Customer) {
                removeById(id);
            }
        }
    }

    @Override
    public void checkCustomerExists(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("客户Id为空");
        }

        boolean exists = baseMapper.exists(new LambdaQueryWrapper<Customer>().eq(Customer::getId, id));
        if (!exists) {
            throw new MyException("客户不存在:{}", id);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditPass(AuditPassDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        auditDTO.validate();

        Long[] ids = auditDTO.getIds();
        for (Long id : ids) {
            Customer Customer = getById(id);
            if (null == Customer) {
                throw new MyException("数据不存在,id:{}", id);
            }
            if (1 == Customer.getCheckStatus()) {
                throw new MyException("该数据已审核通过，不能重复操作,id:{}", id);
            }
            Customer.setCheckStatus(1);
            Customer.setStatus(1);
            Customer.setCheckBy(auditDTO.getCheckBy());
            Customer.setCheckTime(new Date());
            updateById(Customer);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void auditRefuse(AuditRefuseDTO auditDTO) {
        if (null == auditDTO) {
            throw new MyException("参数不能为空");
        }
        auditDTO.validate();

        Long[] ids = auditDTO.getIds();
        for (Long id : ids) {
            Customer Customer = getById(id);
            if (null == Customer) {
                throw new MyException("数据不存在,id:{}", id);
            }
            if (2 == Customer.getCheckStatus()) {
                throw new MyException("该数据已审核不通过，不能重复操作,id:{}", id);
            }
            Customer.setCheckStatus(2);
            Customer.setCheckBy(auditDTO.getCheckBy());
            Customer.setCheckTime(new Date());
            Customer.setCheckMessage(auditDTO.getCheckMessage());
            updateById(Customer);
        }
    }
}
