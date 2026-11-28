package com.shumi365.digital.biz.sms.core.basic.service;

import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountSignWhiteAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountSignWhiteUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountSignWhite;
import com.shumi365.digital.biz.sms.core.basic.domain.query.TextSmsAccountSignWhitePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * 短信账号签名白名单管理接口
 * @author qun
 */
public interface ITextSmsAccountSignWhiteService extends BaseService<TextSmsAccountSignWhite> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsAccountSignWhite>
     */
    PageVo<TextSmsAccountSignWhite> listByPage(TextSmsAccountSignWhitePageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsAccountSignWhite
     */
    TextSmsAccountSignWhite selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSmsAccountSignWhite(TextSmsAccountSignWhiteAddDTO addDTO);

    /**
     * 批量添加
     * @param addList 添加参数
     */
    void addSmsAccountSignWhiteBatch(List<TextSmsAccountSignWhiteAddDTO> addList);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSmsAccountSignWhite(TextSmsAccountSignWhiteUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteSmsAccountSignWhite(Long[] ids);
}