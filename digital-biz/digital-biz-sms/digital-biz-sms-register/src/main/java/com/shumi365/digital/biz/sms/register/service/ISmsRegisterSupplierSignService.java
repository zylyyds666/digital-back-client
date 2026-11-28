package com.shumi365.digital.biz.sms.register.service;


import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierSignAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterSupplierSignUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierSign;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterSupplierSignPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * 运营商签名管理接口
 * @author qun
 */
public interface ISmsRegisterSupplierSignService extends BaseService<SmsRegisterSupplierSign> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsGatewaySign>
     */
    PageVo<SmsRegisterSupplierSign> listByPage(SmsRegisterSupplierSignPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return SmsGatewaySign
     */
    SmsRegisterSupplierSign selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsGatewaySign(SmsRegisterSupplierSignAddDTO addDTO);

    /**
     * 批量添加
     * @param addList 添加参数
     */
    void addSmsGatewaySignBatch(List<SmsRegisterSupplierSignAddDTO> addList);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsGatewaySign(SmsRegisterSupplierSignUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteSmsGatewaySign(Long[] ids);

    /**
     * 审核通过
     *
     * @param auditDTO
     */
    void auditPassSmsGatewaySign(AuditPassDTO auditDTO);

    /**
     * 审核拒绝
     *
     * @param auditDTO
     */
    void auditRefuseSmsGatewaySign(AuditRefuseDTO auditDTO);


}
