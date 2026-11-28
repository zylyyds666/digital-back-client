package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysArea;

/**
 * 地域分页查询
 */
@Schema(description = "地域分页查询")
@Data
public class SysAreaPageQuery extends AbstractPageQuery<SysArea> {

    @Schema(description = "上级编码")
    private String parentCode;

    @Schema(description = "地域编码")
    private String areaCode;

    @Schema(description = "地域名称")
    private String areaName;

    @Override
    public LambdaQueryWrapper<SysArea> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysArea> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(parentCode), SysArea::getParentCode, StrUtil.trim(parentCode));
        queryWrapper.eq(StrUtil.isNotBlank(areaCode), SysArea::getAreaCode, StrUtil.trim(areaCode));
        queryWrapper.like(StrUtil.isNotBlank(areaName), SysArea::getAreaName, StrUtil.trim(areaName));

        queryWrapper.orderByAsc(SysArea::getAreaCode);

        return queryWrapper;
    }
}
