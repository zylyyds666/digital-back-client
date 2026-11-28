package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileWhiteAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileWhiteUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountMobileWhite;
import com.shumi365.digital.biz.sms.core.basic.domain.query.TextSmsAccountMobileWhitePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * 短信账号号码白名单管理接口
 * @author qun
 */
public interface ITextSmsAccountMobileWhiteService extends BaseService<TextSmsAccountMobileWhite> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsAccountMobileWhite>
     */
    PageVo<TextSmsAccountMobileWhite> listByPage(TextSmsAccountMobileWhitePageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsAccountMobileWhite
     */
    TextSmsAccountMobileWhite selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsAccountMobileWhite(TextSmsAccountMobileWhiteAddDTO addDTO);

    /**
     * 批量添加
     * @param addList 添加参数
     */
    void addSmsAccountMobileWhiteBatch(List<TextSmsAccountMobileWhiteAddDTO> addList);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsAccountMobileWhite(TextSmsAccountMobileWhiteUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteSmsAccountMobileWhite(Long[] ids);
}