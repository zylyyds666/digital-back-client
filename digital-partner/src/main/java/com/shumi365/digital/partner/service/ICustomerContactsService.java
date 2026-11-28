package com.shumi365.digital.partner.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.partner.domain.dto.CustomerContactsAddDTO;
import com.shumi365.digital.partner.domain.dto.CustomerContactsUpdateDTO;
import com.shumi365.digital.partner.domain.entity.CustomerContacts;
import com.shumi365.digital.partner.domain.query.CustomerContactsPageQuery;

/**
 * 客户联系人接口
 * @author qun
 */
public interface ICustomerContactsService extends BaseService<CustomerContacts> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<CustomerContacts>
     */
    PageVo<CustomerContacts> listByPage(CustomerContactsPageQuery pageQuery);

    /**
     * 根据ID获取
     * @param id ID
     * @return CustomerContacts
     */
    CustomerContacts selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addCustomerContacts(CustomerContactsAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateCustomerContacts(CustomerContactsUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteCustomerContactsByIds(Long[] ids);
}