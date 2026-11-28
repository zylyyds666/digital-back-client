package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileWhite;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "携号转网分页查询")
@Data
public class SmsMobileWhitePageQuery extends AbstractPageQuery<SmsMobileWhite> {

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper<SmsMobileWhite> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsMobileWhite> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(mobile), SmsMobileWhite::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(StrUtil.isNotBlank(remark), SmsMobileWhite::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(SmsMobileWhite::getCreateTime);

        return queryWrapper;
    }
}
