package com.shumi365.digital.partner.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.partner.domain.dto.CustomerConfigDTO;
import com.shumi365.digital.partner.domain.entity.CustomerConfig;
import com.shumi365.digital.partner.mapper.CustomerConfigMapper;
import com.shumi365.digital.partner.service.ICustomerConfigService;
import com.shumi365.digital.partner.service.ICustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 客户配置接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerConfigServiceImpl extends BaseServiceImpl<CustomerConfigMapper, CustomerConfig> implements ICustomerConfigService {

    private final ICustomerService customerService;

    @Override
    public CustomerConfig selectByCustomerId(Long customerId) {
        return baseMapper.selectById(customerId);
    }

    @Override
    public void addCustomerConfig(CustomerConfigDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        customerService.checkCustomerExists(addDTO.getCustomerId());

        CustomerConfig CustomerConfig = BeanUtil.toBean(addDTO, CustomerConfig.class);

        baseMapper.insert(CustomerConfig);
    }

    @Override
    public void updateCustomerConfig(CustomerConfigDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        Long customerId = updateDTO.getCustomerId();

        CustomerConfig CustomerConfig = getById(customerId);
        if (null == CustomerConfig) {
            throw new MyException("配置不存在");
        }

        CustomerConfig.setAuditType(updateDTO.getAuditType());

        baseMapper.updateById(CustomerConfig);
    }
}