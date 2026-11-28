package com.shumi365.digital.biz.sms.register.service;


import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomSignAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomSignUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSign;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomSignPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * 客户签名管理接口
 * @author qun
 */
public interface ISmsRegisterCustomSignService extends BaseService<SmsRegisterCustomSign> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<SmsRegisterCustomSign>
     */
    PageVo<SmsRegisterCustomSign> listByPage(SmsRegisterCustomSignPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return SmsRegisterCustomSign
     */
    SmsRegisterCustomSign selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsAccountSign(SmsRegisterCustomSignAddDTO addDTO);

    /**
     * 批量添加
     * @param addList 添加参数
     */
    void addSmsAccountSignBatch(List<SmsRegisterCustomSignAddDTO> addList);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsAccountSign(SmsRegisterCustomSignUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteSmsAccountSign(Long[] ids);

    /**
     * 根据客户id查询
     * @param pageQuery
     * @return
     */
    List<SmsRegisterCustomSign>selectSmsRegisterCustomSignList(SmsRegisterCustomSignPageQuery pageQuery);



    /**
     * 审核通过
     *
     * @param auditDTO
     */
    void auditPassSmsAccountSign(AuditPassDTO auditDTO);

    /**
     * 审核拒绝
     *
     * @param auditDTO
     */
    void auditRefuseSmsAccountSign(AuditRefuseDTO auditDTO);

}
