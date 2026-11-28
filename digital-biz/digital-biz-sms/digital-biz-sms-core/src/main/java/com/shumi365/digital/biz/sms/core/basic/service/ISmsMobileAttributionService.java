package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileAttributionAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileAttribution;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileAttributionPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 号码归属地接口
 * @author qun
 */
public interface ISmsMobileAttributionService extends BaseService<SmsMobileAttribution> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsMobileAttribution>
     */
    PageVo<SmsMobileAttribution> listByPage(SmsMobileAttributionPageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsMobileAttribution(SmsMobileAttributionAddDTO addDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsMobileAttributionByIds(String[] ids);
}