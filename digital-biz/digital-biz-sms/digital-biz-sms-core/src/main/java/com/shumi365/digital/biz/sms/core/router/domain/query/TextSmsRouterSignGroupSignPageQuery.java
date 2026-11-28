package com.shumi365.digital.biz.sms.core.router.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterSignGroupSign;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信路由分页查询")
@Data
public class TextSmsRouterSignGroupSignPageQuery extends AbstractPageQuery<TextSmsRouterSignGroupSign> {

    @Schema(description = "路由签名分组ID")
    private Long routerSignGroupId;

    @Schema(description = "签名")
    private String signName;

    @Override
    public LambdaQueryWrapper<TextSmsRouterSignGroupSign> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsRouterSignGroupSign> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(routerSignGroupId), TextSmsRouterSignGroupSign::getRouterSignGroupId, routerSignGroupId);
        queryWrapper.like(StrUtil.isNotBlank(signName), TextSmsRouterSignGroupSign::getSignName, StrUtil.trim(signName));

        queryWrapper.orderByDesc(TextSmsRouterSignGroupSign::getCreateTime);

        return queryWrapper;
    }
}
