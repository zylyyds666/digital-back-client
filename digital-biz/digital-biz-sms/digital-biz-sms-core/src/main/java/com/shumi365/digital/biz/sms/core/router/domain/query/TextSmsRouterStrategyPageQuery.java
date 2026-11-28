package com.shumi365.digital.biz.sms.core.router.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterStrategy;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信路由策略分页查询")
@Data
public class TextSmsRouterStrategyPageQuery extends AbstractPageQuery<TextSmsRouterStrategy> {

    @Schema(description = "路由Id")
    private Long routerId;

    @Schema(description = "策略名称")
    private String strategyName;

    @Schema(description = "验证码：0-否 1-是")
    private Integer captchaFlag;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;

    @Schema(description = "地区代码")
    private String areaCode;

    @Schema(description = "路由签名分组ID")
    private Long routerSignGroupId;

    @Schema(description = "描述")
    private String remark;

    @Override
    public LambdaQueryWrapper<TextSmsRouterStrategy> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsRouterStrategy> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(routerId), TextSmsRouterStrategy::getRouterId, routerId);
        queryWrapper.like(StrUtil.isNotBlank(strategyName), TextSmsRouterStrategy::getStrategyName, StrUtil.trim(strategyName));
        queryWrapper.eq(ObjUtil.isNotNull(captchaFlag), TextSmsRouterStrategy::getCaptchaFlag, captchaFlag);
        queryWrapper.like(StrUtil.isNotBlank(areaCode), TextSmsRouterStrategy::getAreaCode, StrUtil.trim(areaCode));
        queryWrapper.eq(ObjUtil.isNotNull(routerSignGroupId), TextSmsRouterStrategy::getRouterSignGroupId, routerSignGroupId);
        queryWrapper.like(ObjUtil.isNotNull(operator), TextSmsRouterStrategy::getOperator, operator);
        queryWrapper.like(StrUtil.isNotBlank(remark), TextSmsRouterStrategy::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByAsc(TextSmsRouterStrategy::getOperator);
        queryWrapper.orderByDesc(TextSmsRouterStrategy::getCreateTime);

        return queryWrapper;
    }
}
