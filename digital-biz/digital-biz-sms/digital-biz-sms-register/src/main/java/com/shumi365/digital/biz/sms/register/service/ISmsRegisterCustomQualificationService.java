package com.shumi365.digital.biz.sms.register.service;


import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomQualificationAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomQualificationUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualification;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomQualificationPageQuery;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomQualificationQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * 客户资质管理接口
 *
 * @author qun
 */
public interface ISmsRegisterCustomQualificationService extends BaseService<SmsRegisterCustomQualification> {

    /**
     * 分页查询
     *
     * @param pageQuery 参数
     * @return 结果 PageVo<SmsRegisterCustomQualification>
     */
    PageVo<SmsRegisterCustomQualification> listByPage(SmsRegisterCustomQualificationPageQuery pageQuery);

    /**
     * 根据id获取
     *
     * @param id 主键
     * @return SmsRegisterCustomQualification
     */
    SmsRegisterCustomQualification selectById(Long id);

    /**
     * 添加
     *
     * @param addDTO 添加参数
     */
    void addSmsAccountQualification(SmsRegisterCustomQualificationAddDTO addDTO);

    /**
     * 批量添加
     *
     * @param addList 添加参数
     */
    void addSmsAccountQualificationBatch(List<SmsRegisterCustomQualificationAddDTO> addList);

    /**
     * 修改
     *
     * @param updateDTO 修改参数
     */
    void updateSmsAccountQualification(SmsRegisterCustomQualificationUpdateDTO updateDTO);

    /**
     * 删除
     *
     * @param ids 主键
     */
    void deleteSmsAccountQualification(Long[] ids);

    /**
     * 更具客户id查询
     * @return
     */
    List<SmsRegisterCustomQualification> selectSmsRegisterCustomQualification(SmsRegisterCustomQualificationQuery query);


    /**
     * 审核通过
     *
     * @param auditDTO
     */
    void auditPassQualification(AuditPassDTO auditDTO);

    /**
     * 审核拒绝
     *
     * @param auditDTO
     */
    void auditRefuseQualification(AuditRefuseDTO auditDTO);

}
