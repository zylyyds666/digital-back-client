package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysCategory;

/**
 * 分类分页查询
 */
@Schema(description = "分类分页查询")
@Data
public class SysCategoryPageQuery extends AbstractPageQuery<SysCategory> {

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "状态：0正常 1禁用")
    private Integer status;

    @Override
    public LambdaQueryWrapper addLambdaQueryCondition() {
        LambdaQueryWrapper<SysCategory> queryWrapper =  new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(name), SysCategory::getName, StrUtil.trim(name));
        queryWrapper.eq(ObjUtil.isNotNull(status), SysCategory::getStatus, status);

        queryWrapper.orderByAsc(SysCategory::getSortNum);
        queryWrapper.orderByDesc(SysCategory::getCreateTime);

        return queryWrapper;
    }
}
