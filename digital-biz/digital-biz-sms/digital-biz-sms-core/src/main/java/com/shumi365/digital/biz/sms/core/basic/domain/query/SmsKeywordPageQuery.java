package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeyword;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "关键字分页查询")
@Data
public class SmsKeywordPageQuery extends AbstractPageQuery<SmsKeyword> {

    @Schema(description = "分组Id")
    private Long groupId;

    @Schema(description = "关键词")
    private String keyword;

    @Override
    public LambdaQueryWrapper<SmsKeyword> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsKeyword> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(groupId), SmsKeyword::getGroupId, groupId);
        queryWrapper.like(StrUtil.isNotBlank(keyword), SmsKeyword::getKeyword, StrUtil.trim(keyword));

        queryWrapper.orderByDesc(SmsKeyword::getCreateTime);

        return queryWrapper;
    }
}
