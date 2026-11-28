package com.shumi365.digital.biz.sms.register.service;


import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomTemplateAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomTemplateUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomTemplate;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomTemplatePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * 客户模板管理接口
 * @author qun
 */
public interface ISmsRegisterCustomTemplateService extends BaseService<SmsRegisterCustomTemplate> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsAccountTemplate>
     */
    PageVo<SmsRegisterCustomTemplate> listByPage(SmsRegisterCustomTemplatePageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return SmsAccountTemplate
     */
    SmsRegisterCustomTemplate selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsAccountTemplate(SmsRegisterCustomTemplateAddDTO addDTO);

    /**
     * 批量添加
     * @param addList 添加参数
     */
    void addSmsAccountTemplateBatch(List<SmsRegisterCustomTemplateAddDTO> addList);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsAccountTemplate(SmsRegisterCustomTemplateUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteSmsAccountTemplate(Long[] ids);

    /**
     * 审核通过
     *
     * @param auditDTO
     */
    void auditPassSmsCustomTemplate(AuditPassDTO auditDTO);

    /**
     * 审核拒绝
     *
     * @param auditDTO
     */
    void auditRefuseSmsCustomTemplate(AuditRefuseDTO auditDTO);

}
