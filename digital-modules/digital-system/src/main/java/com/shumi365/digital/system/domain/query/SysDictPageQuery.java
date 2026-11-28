package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysDict;

/**
 * 字典分页查询
 */
@Schema(description = "字典分页查询")
@Data
public class SysDictPageQuery extends AbstractPageQuery<SysDict> {

    @Schema(description = "字典类型")
    private String dictType;

    @Schema(description = "字典名称")
    private String dictName;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper<SysDict> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysDict> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(dictType), SysDict::getDictType, dictType);
        queryWrapper.like(StrUtil.isNotBlank(dictName), SysDict::getDictName, StrUtil.trim(dictName));
        queryWrapper.like(StrUtil.isNotBlank(remark), SysDict::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByAsc(SysDict::getSortNum);
        queryWrapper.orderByAsc(SysDict::getDictType);

        return queryWrapper;
    }
}
