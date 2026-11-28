package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsMobileRangeAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileRange;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsMobileRangePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 号段接口
 * @author qun
 */
public interface ISmsMobileRangeService extends BaseService<SmsMobileRange> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsMobileRange>
     */
    PageVo<SmsMobileRange> listByPage(SmsMobileRangePageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsMobileRange(SmsMobileRangeAddDTO addDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsMobileRangeByIds(String[] ids);
}