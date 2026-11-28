package com.shumi365.digital.biz.sms.material.service;


import com.shumi365.digital.biz.sms.material.domain.dto.AimMaterialAddDTO;
import com.shumi365.digital.biz.sms.material.domain.entity.AimMaterial;
import com.shumi365.digital.biz.sms.material.domain.query.AimMaterialPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * aim短信素材管理接口
 */
public interface IAimMaterialService extends BaseService<AimMaterial> {

    /**
     * 分页查询
     *
     * @param pageQuery 参数
     * @return PageVo<AimSmsFodder>
     */
    PageVo<AimMaterial> listByPage(AimMaterialPageQuery pageQuery);

    /**
     * 根据id获取
     *
     * @param id 主键
     * @return AimSmsFodder
     */
    AimMaterial selectById(Long id);

    /**
     * 添加
     *
     * @param addDTO 添加参数
     */
    void addAimSmsFodder(AimMaterialAddDTO addDTO);


    /**
     * 删除
     *
     * @param ids 主键
     */
    void deleteAimSmsFodder(Long[] ids);

    /**
     * 启用
     */
    void enableAimSmsFodder(Long id);

    /**
     * 禁用
     */
    void disableAimSmsFodder(Long id);


    /**
     * 审核通过
     */
    void checkPass(AuditPassDTO auditPassDTO);

    /**
     * 审核不通过
     */
    void checkRefuse(AuditRefuseDTO auditRefuseDTO);
}
