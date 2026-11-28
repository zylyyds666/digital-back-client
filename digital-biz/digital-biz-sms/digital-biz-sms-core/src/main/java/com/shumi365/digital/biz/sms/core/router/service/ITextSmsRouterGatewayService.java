package com.shumi365.digital.biz.sms.core.router.service;

import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterGatewayAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterGatewayUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterGateway;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterGatewayPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 文本短信路由通道管理接口
 * @author qun
 */
public interface ITextSmsRouterGatewayService extends BaseService<TextSmsRouterGateway> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsRouterGateway>
     */
    PageVo<TextSmsRouterGateway> listByPage(TextSmsRouterGatewayPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsRouterGateway
     */
    TextSmsRouterGateway selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addRouterGateway(TextSmsRouterGatewayAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateRouterGateway(TextSmsRouterGatewayUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteRouterGateway(Long[] ids);

    /**
     * 检测路由通道是否唯一
     * @param id 主键
     * @param routerId 路由id
     * @param gateway 通道编号
     */
    void checkRouterGatewayUnique(Long id, String routerId, String gateway);
}