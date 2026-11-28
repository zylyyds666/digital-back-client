package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeywordGroup;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "关键字分组分页查询")
@Data
public class SmsKeywordGroupPageQuery extends AbstractPageQuery<SmsKeywordGroup> {

    @Schema(description = "分组名称")
    private String groupName;

    @Schema(description = "分组类别：0-系统 1-自定义")
    private Integer groupType;

    @Schema(description = "描述")
    private String remark;

    @Override
    public LambdaQueryWrapper<SmsKeywordGroup> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsKeywordGroup> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(groupName), SmsKeywordGroup::getGroupName, StrUtil.trim(groupName));
        queryWrapper.eq(ObjUtil.isNotNull(groupType), SmsKeywordGroup::getGroupType, groupType);
        queryWrapper.like(StrUtil.isNotBlank(remark), SmsKeywordGroup::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(SmsKeywordGroup::getCreateTime);

        return queryWrapper;
    }
}
