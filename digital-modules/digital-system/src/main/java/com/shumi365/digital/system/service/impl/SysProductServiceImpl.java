package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysProductAddDTO;
import com.shumi365.digital.system.domain.dto.SysProductUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysProduct;
import com.shumi365.digital.system.domain.query.SysProductPageQuery;
import com.shumi365.digital.system.mapper.SysProductMapper;
import com.shumi365.digital.system.service.ISysProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


/**
 * 产品接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysProductServiceImpl extends BaseServiceImpl<SysProductMapper, SysProduct> implements ISysProductService {

    @Override
    public PageVo<SysProduct> listByPage(SysProductPageQuery sysProductPageQuery) {
        Page<SysProduct> page = this.page(sysProductPageQuery.toPage(), sysProductPageQuery.toLambdaQueryWrapper());
        page.getRecords().forEach(sysProduct -> sysProduct.setParentName(selectProductNameByProductCode(sysProduct.getParentCode())));
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SysProduct selectById(String id) {
        SysProduct sysProduct = getById(id);
        if (null != sysProduct) {
            sysProduct.setParentName(selectProductNameByProductCode(sysProduct.getParentCode()));
        }

        return sysProduct;
    }

    @Override
    public SysProduct selectByProductCode(String productCode) {
        SysProduct sysProduct = getOne(new LambdaQueryWrapper<SysProduct>()
                .eq(SysProduct::getProductCode, productCode)
                .orderByDesc(SysProduct::getCreateTime), false);
        if (null != sysProduct) {
            SysProduct sysProductParent = getOne(new LambdaQueryWrapper<SysProduct>()
                    .eq(SysProduct::getProductCode, sysProduct.getParentCode())
                    .orderByDesc(SysProduct::getCreateTime), false);
            if (null != sysProductParent) {
                sysProduct.setParentName(sysProductParent.getProductName());
            }
        }

        return sysProduct;
    }

    @Override
    public String selectProductNameByProductCode(String ProductCode) {
        SysProduct sysProduct = getOne(new LambdaQueryWrapper<SysProduct>()
                .eq(SysProduct::getProductCode, ProductCode)
                .orderByDesc(SysProduct::getCreateTime), false);

        return null == sysProduct?StrUtil.EMPTY:sysProduct.getProductName();
    }

    @Override
    public List<SysProduct> selectChildrenByProductCode(String productCode) {
        return this.list(new LambdaQueryWrapper<SysProduct>()
                .eq(SysProduct::getParentCode, productCode)
                .orderByAsc(SysProduct::getProductCode));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysProduct(SysProductAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();
        // 检测是否唯一
        checkProductCodeUnique(null, addDTO.getProductCode());
        checkProductNameUnique(null, addDTO.getProductName());

        int productLevel = 1;
        if (!"0".equals(addDTO.getParentCode())) {
            // 检测上级代码是否存在
            SysProduct sysProductParent = selectByProductCode(addDTO.getParentCode());
            if (null == sysProductParent) {
                throw new MyException("上级代码不存在");
            }
            productLevel = sysProductParent.getProductLevel() + 1;
        }

        SysProduct sysProduct = BeanUtil.toBean(addDTO, SysProduct.class);
        sysProduct.setProductLevel(productLevel);

        this.save(sysProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysProduct(SysProductUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        // 检测是否唯一
        checkProductCodeUnique(updateDTO.getId(), updateDTO.getProductCode());
        checkProductNameUnique(updateDTO.getId(), updateDTO.getProductName());

        SysProduct sysProduct = getById(updateDTO.getId());
        if (null == sysProduct) {
            throw new MyException("数据不存在,id:{}", updateDTO.getId());
        }

        int productLevel = 1;
        if (!"0".equals(updateDTO.getParentCode())) {
            // 检测上级代码是否存在
            SysProduct sysProductParent = selectByProductCode(updateDTO.getParentCode());
            if (null == sysProductParent) {
                throw new MyException("上级代码不存在");
            }
            productLevel = sysProductParent.getProductLevel() + 1;
        }

        BeanUtil.copyProperties(updateDTO, sysProduct, "id");
        sysProduct.setProductLevel(productLevel);

        this.updateById(sysProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysProductByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysProduct sysProduct = this.getById(id);
            if (null != sysProduct) {
                baseMapper.deleteById(id);

               List<SysProduct> list = list(new LambdaQueryWrapper<SysProduct>()
                        .eq(SysProduct::getParentCode, sysProduct.getProductCode())
                        .orderByAsc(SysProduct::getProductCode));
                if (null != list) {
                    list.forEach(sysProductChild ->  baseMapper.deleteById(sysProductChild.getId()));
                }
            }
        }
    }

    @Override
    public void checkProductCodeUnique(Long id, String productCode) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysProduct>().eq(SysProduct::getProductCode, productCode).ne(null != id, SysProduct::getId, id));
        if (exists) {
            throw new MyException("产品代码已存在:{}", productCode);
        }
    }

    @Override
    public void checkProductNameUnique(Long id, String productName) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysProduct>().eq(SysProduct::getProductName, productName).ne(null != id, SysProduct::getId, id));
        if (exists) {
            throw new MyException("产品名称已存在,productName:{}", productName);
        }
    }

    @Override
    public void checkProductCodeExists(String productCode) {
        if (StrUtil.isBlank(productCode)) {
            throw new MyException("产品代码不存在:{}", productCode);
        }
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysProduct>().eq(SysProduct::getProductCode, productCode));
        if (!exists) {
            throw new MyException("产品代码不存在,:{}", productCode);
        }
    }
}