package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileWhiteAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileWhiteUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileWhite;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileWhitePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 白名单接口
 * @author qun
 */
public interface ISmsMobileWhiteService extends BaseService<SmsMobileWhite> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsMobileWhite>
     */
    PageVo<SmsMobileWhite> listByPage(SmsMobileWhitePageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsMobileWhite(SmsMobileWhiteAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsMobileWhite(SmsMobileWhiteUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsMobileWhiteByIds(Long[] ids);
}