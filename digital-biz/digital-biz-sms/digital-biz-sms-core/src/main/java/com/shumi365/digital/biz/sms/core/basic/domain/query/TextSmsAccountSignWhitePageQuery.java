package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountSignWhite;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信账号签名白名单分页查询")
@Data
public class TextSmsAccountSignWhitePageQuery extends AbstractPageQuery<TextSmsAccountSignWhite> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "签名")
    private String signName;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper<TextSmsAccountSignWhite> addLambdaQueryCondition() {
        LambdaQueryWrapper<TextSmsAccountSignWhite> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), TextSmsAccountSignWhite::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), TextSmsAccountSignWhite::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(signName), TextSmsAccountSignWhite::getSignName, StrUtil.trim(signName));
        queryWrapper.like(StrUtil.isNotBlank(remark), TextSmsAccountSignWhite::getRemark, StrUtil.trim(remark));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), TextSmsAccountSignWhite::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), TextSmsAccountSignWhite::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(TextSmsAccountSignWhite::getCreateTime);

        return queryWrapper;
    }
}
