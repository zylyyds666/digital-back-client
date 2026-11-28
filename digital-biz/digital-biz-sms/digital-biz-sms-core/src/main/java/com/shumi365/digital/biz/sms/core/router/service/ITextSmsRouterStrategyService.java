package com.shumi365.digital.biz.sms.core.router.service;

import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterStrategyAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterStrategyUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterStrategy;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterStrategyPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;


/**
 * 文本短信路由策略管理接口
 * @author qun
 */
public interface ITextSmsRouterStrategyService extends BaseService<TextSmsRouterStrategy> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return PageVo<TextSmsRouterStrategy>
     */
    PageVo<TextSmsRouterStrategy> listByPage(TextSmsRouterStrategyPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return TextSmsRouterStrategy
     */
    TextSmsRouterStrategy selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addRouterStrategy(TextSmsRouterStrategyAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateRouterStrategy(TextSmsRouterStrategyUpdateDTO updateDTO);

    /**
     * 删除
     * @param ids 主键
     */
    void deleteRouterStrategy(Long[] ids);

    /**
     * 启用
     * @param id
     */
    void enableRouterStrategy(Long id);

    /**
     * 禁用
     * @param id
     */
    void disableRouterStrategy(Long id);


    /**
     * 允许
     * @param id
     */
    void allowRouterStrategy(Long id);


    /**
     * 拒绝
     * @param id
     */
    void flagRouterStrategy(Long id);

    /**
     * 根据策略名称判断是否唯一
     * @param id 主键
     * @param routerId 路由ID
     * @param routerStrategyName 策略名称
     */
    void checkRouterStrategyNameUnique(Long id, Long routerId, String routerStrategyName);

    /**
     * 根据id判断是否存在
     * @param id 主键
     */
    void checkIdExists(Long id);

    /**
     * 查询最大排序
     * @param operator
     * @return
     */
    int selectMaxSortNum( Integer operator);


    /**
     * 排序值是否存在
     * @param id
     * @param operator
     * @param sortNum
     * @return
     */
    boolean existsSortNum(Long id, Integer operator, int sortNum);
}
