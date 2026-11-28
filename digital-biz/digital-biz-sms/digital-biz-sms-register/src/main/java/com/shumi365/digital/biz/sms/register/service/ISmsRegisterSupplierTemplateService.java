package com.shumi365.digital.biz.sms.register.service;


import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierTemplateAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierTemplateUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierTemplate;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterSupplierTemplatePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * 运营商模板管理接口
 * @author qun
 */
public interface ISmsRegisterSupplierTemplateService extends BaseService<SmsRegisterSupplierTemplate> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsRegisterSupplierTemplate>
     */
    PageVo<SmsRegisterSupplierTemplate> listByPage(SmsRegisterSupplierTemplatePageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return SmsRegisterSupplierTemplate
     */
    SmsRegisterSupplierTemplate selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsGatewayTemplate(SmsRegisterSupplierTemplateAddDTO addDTO);

    /**
     * 批量添加
     * @param addList 添加参数
     */
    void addSmsGatewayTemplateBatch(List<SmsRegisterSupplierTemplateAddDTO> addList);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsGatewayTemplate(SmsRegisterSupplierTemplateUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteSmsGatewayTemplate(Long[] ids);


    /**
     * 审核通过
     *
     * @param auditDTO
     */
    void auditPassSmsGatewayTemplate(AuditPassDTO auditDTO);

    /**
     * 审核拒绝
     *
     * @param auditDTO
     */
    void auditRefuseSmsGatewayTemplate(AuditRefuseDTO auditDTO);

}
