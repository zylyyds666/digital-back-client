package com.shumi365.digital.partner.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.partner.domain.dto.CustomerConfigDTO;
import com.shumi365.digital.partner.domain.entity.CustomerConfig;


/**
 * 客户配置接口
 * @author qun
 */
public interface ICustomerConfigService extends BaseService<CustomerConfig> {

    /**
     * 根据ID获取
     * @param customerId 客户ID
     * @return CustomerConfig
     */
    CustomerConfig selectByCustomerId(Long customerId);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addCustomerConfig(CustomerConfigDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateCustomerConfig(CustomerConfigDTO updateDTO);

}