package com.shumi365.digital.partner.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.partner.domain.dto.SupplierContactsAddDTO;
import com.shumi365.digital.partner.domain.dto.SupplierContactsUpdateDTO;
import com.shumi365.digital.partner.domain.entity.SupplierContacts;
import com.shumi365.digital.partner.domain.query.SupplierContactsPageQuery;

/**
 * 供应商联系人接口
 * @author qun
 */
public interface ISupplierContactsService extends BaseService<SupplierContacts> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SupplierContacts>
     */
    PageVo<SupplierContacts> listByPage(SupplierContactsPageQuery pageQuery);

    /**
     * 根据ID获取
     * @param id ID
     * @return SupplierContacts
     */
    SupplierContacts selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSupplierContacts(SupplierContactsAddDTO addDTO);
    
    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSupplierContacts(SupplierContactsUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSupplierContactsByIds(Long[] ids);
}