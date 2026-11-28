package com.shumi365.digital.partner.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.partner.domain.dto.CustomerAddDTO;
import com.shumi365.digital.partner.domain.dto.CustomerUpdateDTO;
import com.shumi365.digital.partner.domain.entity.Customer;
import com.shumi365.digital.partner.domain.query.CustomerPageQuery;


/**
 * 客户接口
 * @author qun
 */
public interface ICustomerService extends BaseService<Customer> {

    /**
     * 分页查询
     * @param pageQuery 查询参数
     * @return 分页数据
     */
    PageVo<Customer> listByPage(CustomerPageQuery pageQuery);

    /**
     * 根据主键获取
     * @param id 主键
     * @return Customer
     */
    Customer selectById(Long id);

    /**
     * 根据主键获取名称
     * @param id 主键
     * @return String 客户名称
     */
    String selectCustomerNameById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addCustomer(CustomerAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateCustomer(CustomerUpdateDTO updateDTO);

    /**
     * 启用
     * @param id id
     */
    void enableCustomer(Long id);

    /**
     * 禁用
     * @param id id
     */
    void disableCustomer(Long id);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteCustomerByIds(Long[] ids);

    /**
     * 校验客户是否存在
     *
     * @param id id
     */
    void checkCustomerExists(Long id);

    /**
     * 审核通过
     * @param auditDTO 审核参数
     */
    void auditPass(AuditPassDTO auditDTO);

    /**
     * 审核不通过
     * @param auditDTO 审核参数
     */
    void auditRefuse(AuditRefuseDTO auditDTO);

}
