package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountMobileWhite;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信账号号码白名单分页查询")
@Data
public class TextSmsAccountMobileWhitePageQuery extends AbstractPageQuery<TextSmsAccountMobileWhite> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper<TextSmsAccountMobileWhite> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsAccountMobileWhite> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), TextSmsAccountMobileWhite::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), TextSmsAccountMobileWhite::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(mobile), TextSmsAccountMobileWhite::getMobile, StrUtil.trim(mobile));
        queryWrapper.like(StrUtil.isNotBlank(remark), TextSmsAccountMobileWhite::getRemark, StrUtil.trim(remark));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), TextSmsAccountMobileWhite::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), TextSmsAccountMobileWhite::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(TextSmsAccountMobileWhite::getCreateTime);

        return queryWrapper;
    }
}
