package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeyWordUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeywordAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeyword;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsKeywordPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 关键字接口
 * @author qun
 */
public interface ISmsKeywordService extends BaseService<SmsKeyword> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsKeyword>
     */
    PageVo<SmsKeyword> listByPage(SmsKeywordPageQuery pageQuery);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsKeyword(SmsKeywordAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsKeyword(SmsKeyWordUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsKeywordByIds(Long[] ids);
}