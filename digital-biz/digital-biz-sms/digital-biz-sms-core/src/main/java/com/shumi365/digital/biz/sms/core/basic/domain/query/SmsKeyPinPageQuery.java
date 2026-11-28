package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsKeyPin;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "验证码分页查询")
@Data
public class SmsKeyPinPageQuery extends AbstractPageQuery<SmsKeyPin> {

    @Schema(description = "关键词")
    private String keyword;

    @Schema(description = "描述")
    private String remark;

    @Override
    public LambdaQueryWrapper<SmsKeyPin> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsKeyPin> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(keyword), SmsKeyPin::getKeyword, StrUtil.trim(keyword));
        queryWrapper.like(StrUtil.isNotBlank(remark), SmsKeyPin::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(SmsKeyPin::getCreateTime);

        return queryWrapper;
    }
}
