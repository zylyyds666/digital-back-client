package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileBlackUnsubscribeAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileBlackUnsubscribeUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileBlackUnsubscribe;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileBlackUnsubscribePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 退订黑名单接口
 * @author qun
 */
public interface ISmsMobileBlackUnsubscribeService extends BaseService<SmsMobileBlackUnsubscribe> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsMobileBlackUnsubscribe>
     */
    PageVo<SmsMobileBlackUnsubscribe> listByPage(SmsMobileBlackUnsubscribePageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsMobileBlackUnsubscribe(SmsMobileBlackUnsubscribeAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsMobileBlackUnsubscribe(SmsMobileBlackUnsubscribeUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsMobileBlackUnsubscribeByIds(Long[] ids);
}