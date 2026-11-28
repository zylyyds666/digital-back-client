package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsStatusReceipt;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "短信回执状态码分页查询")
@Data
public class SmsStatusReceiptPageQuery extends AbstractPageQuery<SmsStatusReceipt> {

    @Schema(description = "平台：0-系统 1-运营商 2-供应商")
    private Integer platform;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "运营商：0-三网 1-移动 2-联通 3-电信")
    private Integer operator;

    @Schema(description = "错误码")
    private String code;

    @Schema(description = "分类错误码")
    private String categoryCode;

    @Override
    public LambdaQueryWrapper<SmsStatusReceipt> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsStatusReceipt> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(platform), SmsStatusReceipt::getPlatform, platform);
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), SmsStatusReceipt::getSupplierId, supplierId);
        queryWrapper.eq(ObjUtil.isNotNull(operator), SmsStatusReceipt::getOperator, operator);
        queryWrapper.eq(StrUtil.isNotBlank(code), SmsStatusReceipt::getCode, StrUtil.trim(code));
        queryWrapper.eq(StrUtil.isNotBlank(categoryCode), SmsStatusReceipt::getCategoryCode, StrUtil.trim(categoryCode));

        queryWrapper.orderByAsc(SmsStatusReceipt::getPlatform)
                .orderByAsc(SmsStatusReceipt::getSupplierId)
                .orderByAsc(SmsStatusReceipt::getOperator)
                .orderByAsc(SmsStatusReceipt::getCode);

        return queryWrapper;
    }
}
