package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileAttribution;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "号码归属地分页查询")
@Data
public class SmsMobileAttributionPageQuery extends AbstractPageQuery<SmsMobileAttribution> {

    @Schema(description = "号段")
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "城市代码")
    private String cityCode;

    @Override
    public LambdaQueryWrapper<SmsMobileAttribution> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsMobileAttribution> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(mobile), SmsMobileAttribution::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(operator), SmsMobileAttribution::getOperator, operator);
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), SmsMobileAttribution::getProvince, StrUtil.trim(provinceCode));
        queryWrapper.eq(StrUtil.isNotBlank(cityCode), SmsMobileAttribution::getCityCode, StrUtil.trim(cityCode));

        queryWrapper.orderByAsc(SmsMobileAttribution::getMobile);

        return queryWrapper;
    }
}
