package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeywordGroupAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.SmsKeywordGroupUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeywordGroup;
import com.shumi365.digital.biz.sms.core.basic.domain.query.SmsKeywordGroupPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 关键字分组接口
 * @author qun
 */
public interface ISmsKeywordGroupService extends BaseService<SmsKeywordGroup> {

    /**
     * 分页查询
     * @param pageQuery 查询
     * @return PageVo<SmsKeywordGroup>
     */
    PageVo<SmsKeywordGroup> listByPage(SmsKeywordGroupPageQuery pageQuery);

    /**
     * 根据Id获取
     * @param id
     * @return
     */
    SmsKeywordGroup selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsKeywordGroup(SmsKeywordGroupAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsKeywordGroup(SmsKeywordGroupUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteSmsKeywordGroupByIds(Long[] ids);
}