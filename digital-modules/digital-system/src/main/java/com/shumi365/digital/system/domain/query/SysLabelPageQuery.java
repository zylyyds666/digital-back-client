package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysLabel;

/**
 * 标签分页查询
 */
@Schema(description = "标签分页查询")
@Data
public class SysLabelPageQuery extends AbstractPageQuery<SysLabel> {

    @Schema(description = "标签")
    private String label;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper addLambdaQueryCondition() {
        LambdaQueryWrapper<SysLabel> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(label), SysLabel::getLabel, StrUtil.trim(label));
        queryWrapper.like(StrUtil.isNotBlank(remark), SysLabel::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByAsc(SysLabel::getSortNum);
        queryWrapper.orderByDesc(SysLabel::getCreateTime);

        return queryWrapper;
    }
}
