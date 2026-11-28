package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileRedAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileRedUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountMobileRed;
import com.shumi365.digital.biz.sms.core.basic.domain.query.TextSmsAccountMobileRedPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 短信账号号码红名单管理接口
 * @author qun
 */
public interface ITextSmsAccountMobileRedService extends BaseService<TextSmsAccountMobileRed> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsAccountMobileRed>
     */
    PageVo<TextSmsAccountMobileRed> listByPage(TextSmsAccountMobileRedPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsAccountMobileRed
     */
    TextSmsAccountMobileRed selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsAccountMobileRed(TextSmsAccountMobileRedAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsAccountMobileRed(TextSmsAccountMobileRedUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteSmsAccountMobileRed(Long[] ids);
}