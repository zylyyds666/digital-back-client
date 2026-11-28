package com.shumi365.digital.biz.sms.core.router.service;

import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterSignGroupAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterSignGroupUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterSignGroup;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterSignGroupPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 文本短信路由签名分组管理接口
 * @author qun
 */
public interface ITextSmsRouterSignGroupService extends BaseService<TextSmsRouterSignGroup> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsRouterSignGroup>
     */
    PageVo<TextSmsRouterSignGroup> listByPage(TextSmsRouterSignGroupPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsRouterSignGroup
     */
    TextSmsRouterSignGroup selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addRouterSignGroup(TextSmsRouterSignGroupAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateRouterSignGroup(TextSmsRouterSignGroupUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteRouterSignGroup(Long[] ids);

    /**
     * 根据路由签名分组名称判断是否唯一
     * @param id 主键
     * @param routerSignGroupName 路由签名分组名称
     */
    void checkRouterSignGroupNameUnique(Long id, String routerSignGroupName);

    /**
     * 根据id判断是否存在
     * @param id 主键
     */
    void checkIdExists(Long id);
}