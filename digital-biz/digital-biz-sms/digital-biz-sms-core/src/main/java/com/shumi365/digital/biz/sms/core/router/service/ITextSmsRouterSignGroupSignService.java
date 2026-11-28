package com.shumi365.digital.biz.sms.core.router.service;

import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterSignGroupSignAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterSignGroupSign;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterSignGroupSignPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 文本短信路由签名分组签名管理接口
 * @author qun
 */
public interface ITextSmsRouterSignGroupSignService extends BaseService<TextSmsRouterSignGroupSign> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsRouterSignGroupSign>
     */
    PageVo<TextSmsRouterSignGroupSign> listByPage(TextSmsRouterSignGroupSignPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsRouterSignGroupSign
     */
    TextSmsRouterSignGroupSign selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addRouterSignGroupSign(TextSmsRouterSignGroupSignAddDTO addDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteRouterSignGroupSign(Long[] ids);
}