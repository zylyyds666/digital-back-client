package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileBlackUnsubscribe;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "退订黑名单分页查询")
@Data
public class SmsMobileBlackUnsubscribePageQuery extends AbstractPageQuery<SmsMobileBlackUnsubscribe> {

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper<SmsMobileBlackUnsubscribe> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsMobileBlackUnsubscribe> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(mobile), SmsMobileBlackUnsubscribe::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(StrUtil.isNotBlank(remark), SmsMobileBlackUnsubscribe::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(SmsMobileBlackUnsubscribe::getCreateTime);

        return queryWrapper;
    }
}
