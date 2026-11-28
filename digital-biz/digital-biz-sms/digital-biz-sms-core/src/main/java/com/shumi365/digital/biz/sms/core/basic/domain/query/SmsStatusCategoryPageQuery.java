package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusCategory;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "短信状态码分类分页查询")
@Data
public class SmsStatusCategoryPageQuery extends AbstractPageQuery<SmsStatusCategory> {

    @Schema(description = "名称")
    private String name;

    @Schema(description = "错误码")
    private String code;

    @Override
    public LambdaQueryWrapper<SmsStatusCategory> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsStatusCategory> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(name), SmsStatusCategory::getName, StrUtil.trim(name));
        queryWrapper.eq(StrUtil.isNotBlank(code), SmsStatusCategory::getCode, StrUtil.trim(code));

        queryWrapper.orderByAsc(SmsStatusCategory::getCode);

        return queryWrapper;
    }
}
