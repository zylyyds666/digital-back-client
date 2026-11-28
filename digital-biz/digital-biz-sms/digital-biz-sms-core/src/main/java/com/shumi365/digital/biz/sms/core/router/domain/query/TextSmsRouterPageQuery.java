package com.shumi365.digital.biz.sms.core.router.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouter;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信路由分页查询")
@Data
public class TextSmsRouterPageQuery extends AbstractPageQuery<TextSmsRouter> {

    @Schema(description = "路由名称")
    private String routerName;

    @Schema(description = "描述")
    private String remark;

    @Schema(description = "业务类型：字典business_ype")
    private String businessType;

    @Schema(description = "id")
    private Long routerId;

    @Schema(description = "是否默认：0-否 1-是")
    private Integer defaultFlag;

    @Override
    public LambdaQueryWrapper<TextSmsRouter> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsRouter> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(routerName), TextSmsRouter::getRouterName, StrUtil.trim(routerName));
        queryWrapper.like(StrUtil.isNotBlank(remark), TextSmsRouter::getRemark, StrUtil.trim(remark));
        queryWrapper.eq(StrUtil.isNotBlank(businessType), TextSmsRouter::getBusinessType, businessType);
        queryWrapper.eq(ObjUtil.isNotNull(defaultFlag), TextSmsRouter::getDefaultFlag, defaultFlag);
        if (routerId != null) {
            queryWrapper.last("ORDER BY CASE WHEN id = "+routerId +" THEN 0 ELSE 1 END ,create_time DESC");
        }else {
            queryWrapper.orderByDesc(TextSmsRouter::getDefaultFlag);
            queryWrapper.orderByDesc(TextSmsRouter::getCreateTime);
        }

        return queryWrapper;
    }
}
