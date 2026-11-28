package com.shumi365.digital.biz.sms.core.router.mapper;

import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterStrategy;
import com.shumi365.digital.core.base.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 文本短信路由策略数据处理层
 *
 * @author qun
 */
public interface TextSmsRouterStrategyMapper extends BaseMapperPlus<TextSmsRouterStrategy> {

    @Select("select IFNULL(max(sort_num), 0) from text_sms_router_strategy where del_flag=0  and operator=#{operator}")
    int selectMaxSortNum(@Param("operator") Integer operator);

}
