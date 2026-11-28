package com.shumi365.digital.partner.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.partner.domain.dto.SupplierConfigDTO;
import com.shumi365.digital.partner.domain.entity.SupplierConfig;
import com.shumi365.digital.partner.mapper.SupplierConfigMapper;
import com.shumi365.digital.partner.service.ISupplierConfigService;
import com.shumi365.digital.partner.service.ISupplierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 供应商配置接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SupplierConfigServiceImpl extends BaseServiceImpl<SupplierConfigMapper, SupplierConfig> implements ISupplierConfigService {

    private final ISupplierService supplierService;

    @Override
    public SupplierConfig selectBySupplierId(Long supplierId) {
        return getById(supplierId);
    }

    @Override
    public void addSupplierConfig(SupplierConfigDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        supplierService.checkSupplierExists(addDTO.getSupplierId());

        SupplierConfig SupplierConfig = BeanUtil.toBean(addDTO, SupplierConfig.class);

        save(SupplierConfig);
    }

    @Override
    public void updateSupplierConfig(SupplierConfigDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        Long supplierId = updateDTO.getSupplierId();

        SupplierConfig SupplierConfig = getById(supplierId);
        if (null == SupplierConfig) {
            throw new MyException("配置不存在");
        }

        SupplierConfig.setAuditType(updateDTO.getAuditType());

        updateById(SupplierConfig);
    }
}