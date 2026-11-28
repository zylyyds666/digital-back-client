package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountMobileRed;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信账号号码红名单分页查询")
@Data
public class TextSmsAccountMobileRedPageQuery extends AbstractPageQuery<TextSmsAccountMobileRed> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper<TextSmsAccountMobileRed> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsAccountMobileRed> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), TextSmsAccountMobileRed::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), TextSmsAccountMobileRed::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(mobile), TextSmsAccountMobileRed::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), TextSmsAccountMobileRed::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), TextSmsAccountMobileRed::getGateway, StrUtil.trim(gateway));
        queryWrapper.like(StrUtil.isNotBlank(remark), TextSmsAccountMobileRed::getRemark, StrUtil.trim(remark));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), TextSmsAccountMobileRed::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), TextSmsAccountMobileRed::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(TextSmsAccountMobileRed::getCreateTime);

        return queryWrapper;
    }
}
