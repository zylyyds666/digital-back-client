package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysDictData;

/**
 * 字典数据分页查询
 */
@Schema(description = "字典数据分页查询")
@Data
public class SysDictDataPageQuery extends AbstractPageQuery<SysDictData> {

    @Schema(description = "字典id")
    private Long dictId;

    @Schema(description = "字典类型")
    private String dictType;

    @Schema(description = "字典标签")
    private String dictLabel;

    @Schema(description = "字典键值")
    private String dictValue;

    @Schema(description = "是否启用 0启用 1停用")
    private Integer status;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper addLambdaQueryCondition() {
        LambdaQueryWrapper<SysDictData> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(dictId), SysDictData::getDictId, dictId);
        queryWrapper.eq(StrUtil.isNotBlank(dictType), SysDictData::getDictType, dictType);
        queryWrapper.like(StrUtil.isNotBlank(dictLabel), SysDictData::getDictLabel, StrUtil.trim(dictLabel));
        queryWrapper.eq(StrUtil.isNotBlank(dictValue), SysDictData::getDictValue, dictValue);
        queryWrapper.eq(ObjUtil.isNotNull(status), SysDictData::getStatus, status);
        queryWrapper.like(ObjUtil.isNotNull(remark), SysDictData::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByAsc(SysDictData::getDictType);
        queryWrapper.orderByAsc(SysDictData::getSortNum);
        queryWrapper.orderByAsc(SysDictData::getDictValue);

        return queryWrapper;
    }
}
