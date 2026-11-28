package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileRange;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "携号转网分页查询")
@Data
public class SmsMobileRangePageQuery extends AbstractPageQuery<SmsMobileRange> {

    @Schema(description = "号段")
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;

    @Override
    public LambdaQueryWrapper<SmsMobileRange> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsMobileRange> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(mobile), SmsMobileRange::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(operator), SmsMobileRange::getOperator, operator);

        queryWrapper.orderByDesc(SmsMobileRange::getCreateTime);

        return queryWrapper;
    }
}
