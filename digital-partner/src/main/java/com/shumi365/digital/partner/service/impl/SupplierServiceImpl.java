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
import com.shumi365.digital.partner.domain.dto.SupplierAddDTO;
import com.shumi365.digital.partner.domain.dto.SupplierUpdateDTO;
import com.shumi365.digital.partner.domain.entity.Supplier;
import com.shumi365.digital.partner.domain.query.SupplierPageQuery;
import com.shumi365.digital.partner.mapper.SupplierMapper;
import com.shumi365.digital.partner.service.ISupplierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
 * 供应商接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SupplierServiceImpl extends BaseServiceImpl<SupplierMapper, Supplier> implements ISupplierService {

    @Override
    public PageVo<Supplier> listByPage(SupplierPageQuery pageQuery) {
        Page<Supplier> page = baseMapper.selectPage(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public Supplier selectById(Long id) {
        return baseMapper.selectById(id);
    }

    @Override
    public String selectSupplierNameById(Long id) {
        Supplier Supplier = selectById(id);

        return null == Supplier ? "" : Supplier.getSupplierName();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSupplier(SupplierAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        Supplier Supplier = BeanUtil.toBean(addDTO, Supplier.class);
        save(Supplier);
    }

    @Override
    public void updateSupplier(SupplierUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        Long id = updateDTO.getId();
        Supplier Supplier = getById(id);
        if (null == Supplier) {
            throw new MyException("数据不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, Supplier, "id");

        updateById(Supplier);
    }

    @Override
    public void enableSupplier(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }

        Supplier Supplier = getById(id);
        if (null == Supplier) {
            throw new MyException("数据不存在");
        }

        if (0 == Supplier.getStatus()) {
            throw new MyException("状态为未审核，不能操作");
        }

        if (2 == Supplier.getStatus()) {
            Supplier.setStatus(1);
            updateById(Supplier);
        }
    }

    @Override
    public void disableSupplier(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("客户Id不能为空");
        }

        Supplier Supplier = getById(id);
        if (null == Supplier) {
            throw new MyException("数据不存在");
        }

        if (0 == Supplier.getStatus()) {
            throw new MyException("状态为未审核，不能操作");
        }

        if (1 == Supplier.getStatus()) {
            Supplier.setStatus(2);
            updateById(Supplier);
        }
    }

    @Override
    public void deleteSupplierByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            Supplier Supplier = getById(id);
            if (null != Supplier) {
                removeById(id);
            }
        }
    }

    @Override
    public void checkSupplierExists(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("供应商Id为空");
        }

        boolean exists = baseMapper.exists(new LambdaQueryWrapper<Supplier>().eq(Supplier::getId, id));
        if (!exists) {
            throw new MyException("供应商不存在:{}", id);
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
            Supplier Supplier = getById(id);
            if (null == Supplier) {
                throw new MyException("数据不存在,id:{}", id);
            }
            if (1 == Supplier.getCheckStatus()) {
                throw new MyException("该数据已审核通过，不能重复操作,id:{}", id);
            }
            Supplier.setCheckStatus(1);
            Supplier.setStatus(1);
            Supplier.setCheckBy(auditDTO.getCheckBy());
            Supplier.setCheckTime(new Date());
            updateById(Supplier);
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
            Supplier Supplier = getById(id);
            if (null == Supplier) {
                throw new MyException("数据不存在,id:{}", id);
            }
            if (2 == Supplier.getCheckStatus()) {
                throw new MyException("该数据已审核不通过，不能重复操作,id:{}", id);
            }
            Supplier.setCheckStatus(2);
            Supplier.setCheckBy(auditDTO.getCheckBy());
            Supplier.setCheckTime(new Date());
            Supplier.setCheckMessage(auditDTO.getCheckMessage());
            updateById(Supplier);
        }
    }
}
