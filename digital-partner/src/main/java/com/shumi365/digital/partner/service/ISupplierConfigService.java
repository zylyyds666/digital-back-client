package com.shumi365.digital.partner.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.partner.domain.dto.SupplierConfigDTO;
import com.shumi365.digital.partner.domain.entity.SupplierConfig;


/**
 * 供应商配置接口
 * @author qun
 */
public interface ISupplierConfigService extends BaseService<SupplierConfig> {

    /**
     * 根据ID获取
     * @param supplierId 供应商Id
     * @return SupplierConfig
     */
    SupplierConfig selectBySupplierId(Long supplierId);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSupplierConfig(SupplierConfigDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSupplierConfig(SupplierConfigDTO updateDTO);
}