package com.shumi365.digital.biz.sms.core.router.service;

import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouter;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 文本短信路由管理接口
 * @author qun
 */
public interface ITextSmsRouterService extends BaseService<TextSmsRouter> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsRouter>
     */
    PageVo<TextSmsRouter> listByPage(TextSmsRouterPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsRouter
     */
    TextSmsRouter selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addRouter(TextSmsRouterAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateRouter(TextSmsRouterUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteRouter(Long[] ids);

    /**
     * 根据路由名称判断是否唯一
     * @param id 主键
     * @param routerName 路由名称
     */
    void checkRouterNameUnique(Long id, String routerName);

    /**
     * 根据id判断是否存在
     * @param id 主键
     */
    void checkIdExists(Long id);

    /**
     * 根据类型查询默认路由
     * @param businessType
     * @return
     */
    TextSmsRouter selectDefaultFlagRouterByBusinessType(String businessType);
}
