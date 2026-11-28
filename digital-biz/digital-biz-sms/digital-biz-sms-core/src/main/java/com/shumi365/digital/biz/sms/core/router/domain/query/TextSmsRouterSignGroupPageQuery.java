package com.shumi365.digital.biz.sms.core.router.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterSignGroup;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信路由组分页查询")
@Data
public class TextSmsRouterSignGroupPageQuery extends AbstractPageQuery<TextSmsRouterSignGroup> {

    @Schema(description = "路由签名分组名称")
    private String routerSignGroupName;

    @Schema(description = "描述")
    private String remark;

    @Override
    public LambdaQueryWrapper<TextSmsRouterSignGroup> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsRouterSignGroup> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(routerSignGroupName), TextSmsRouterSignGroup::getRouterSignGroupName, StrUtil.trim(routerSignGroupName));
        queryWrapper.like(StrUtil.isNotBlank(remark), TextSmsRouterSignGroup::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(TextSmsRouterSignGroup::getCreateTime);

        return queryWrapper;
    }
}
