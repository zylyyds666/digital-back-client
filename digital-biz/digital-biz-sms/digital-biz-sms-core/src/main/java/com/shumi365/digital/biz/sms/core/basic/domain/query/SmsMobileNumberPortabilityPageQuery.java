package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileNumberPortability;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "携号转网分页查询")
@Data
public class SmsMobileNumberPortabilityPageQuery extends AbstractPageQuery<SmsMobileNumberPortability> {

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;

    @Override
    public LambdaQueryWrapper<SmsMobileNumberPortability> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsMobileNumberPortability> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(mobile), SmsMobileNumberPortability::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(operator), SmsMobileNumberPortability::getOperator, operator);

        queryWrapper.orderByDesc(SmsMobileNumberPortability::getCreateTime);

        return queryWrapper;
    }
}
