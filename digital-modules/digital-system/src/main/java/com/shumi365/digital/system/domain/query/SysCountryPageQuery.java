package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysCountry;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 国家（或地区）分页查询
 */
@Schema(description = "国家（或地区）分页查询")
@Data
public class SysCountryPageQuery extends AbstractPageQuery<SysCountry> {

    @Schema(description = "国家(或地区)英文名")
    private String country;

    @Schema(description = "国家(或地区)中文名")
    private String countryChn;

    @Schema(description = "国际域名缩写(代号)")
    private String countryAbbr;

    @Schema(description = "国家(或地区)码(电话代码)")
    private String countryCode;

    @Override
    public LambdaQueryWrapper<SysCountry> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysCountry> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(country), SysCountry::getCountry, country);
        queryWrapper.like(StrUtil.isNotBlank(countryChn), SysCountry::getCountryChn, countryChn);
        queryWrapper.eq(StrUtil.isNotBlank(countryAbbr), SysCountry::getCountryAbbr, countryAbbr);
        queryWrapper.eq(StrUtil.isNotBlank(countryCode), SysCountry::getCountryCode, countryCode);

        queryWrapper.orderByAsc(SysCountry::getCountry);

        return queryWrapper;
    }
}
