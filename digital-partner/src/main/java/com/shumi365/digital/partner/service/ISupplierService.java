package com.shumi365.digital.partner.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.partner.domain.dto.SupplierAddDTO;
import com.shumi365.digital.partner.domain.dto.SupplierUpdateDTO;
import com.shumi365.digital.partner.domain.entity.Supplier;
import com.shumi365.digital.partner.domain.query.SupplierPageQuery;


/**
 * 供应商接口
 * @author qun
 */
public interface ISupplierService extends BaseService<Supplier> {

    /**
     * 分页查询
     * @param pageQuery 查询参数
     * @return 分页数据
     */
    PageVo<Supplier> listByPage(SupplierPageQuery pageQuery);

    /**
     * 根据主键获取
     * @param id 主键
     * @return Supplier
     */
    Supplier selectById(Long id);

    /**
     * 根据主键获取名称
     * @param id 主键
     * @return String 供应商名称
     */
    String selectSupplierNameById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSupplier(SupplierAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSupplier(SupplierUpdateDTO updateDTO);

    /**
     * 启用
     * @param id id
     */
    void enableSupplier(Long id);

    /**
     * 禁用
     * @param id id
     */
    void disableSupplier(Long id);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSupplierByIds(Long[] ids);

    /**
     * 校验客户是否存在
     *
     * @param id id
     */
    void checkSupplierExists(Long id);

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
