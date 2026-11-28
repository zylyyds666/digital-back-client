package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileNumberPortabilityAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileNumberPortability;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileNumberPortabilityPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 携号转网接口
 * @author qun
 */
public interface ISmsMobileNumberPortabilityService extends BaseService<SmsMobileNumberPortability> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsMobileNumberPortability>
     */
    PageVo<SmsMobileNumberPortability> listByPage(SmsMobileNumberPortabilityPageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsMobileNumberPortability(SmsMobileNumberPortabilityAddDTO addDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsMobileNumberPortabilityByIds(Long[] ids);
}