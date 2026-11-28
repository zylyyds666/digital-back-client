package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusSubmit;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "短信提交状态码分页查询")
@Data
public class SmsStatusSubmitPageQuery extends AbstractPageQuery<SmsStatusSubmit> {

    @Schema(description = "错误码")
    private String code;

    @Override
    public LambdaQueryWrapper<SmsStatusSubmit> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsStatusSubmit> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(code), SmsStatusSubmit::getCode, StrUtil.trim(code));

        queryWrapper.orderByAsc(SmsStatusSubmit::getCode);

        return queryWrapper;
    }
}
