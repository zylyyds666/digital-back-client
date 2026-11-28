package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusCategoryAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsStatusCategoryUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusCategory;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsStatusCategoryPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 短信状态码分类接口
 * @author qun
 */
public interface ISmsStatusCategoryService extends BaseService<SmsStatusCategory> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsStatusCategory>
     */
    PageVo<SmsStatusCategory> listByPage(SmsStatusCategoryPageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsStatusCategory(SmsStatusCategoryAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsStatusCategory(SmsStatusCategoryUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsStatusCategoryByIds(Long[] ids);

    /**
     * 检测分类错误码是否存在
     * @param categoryCode 分类错误码
     */
    void checkCategoryCodeExists(String categoryCode);
}