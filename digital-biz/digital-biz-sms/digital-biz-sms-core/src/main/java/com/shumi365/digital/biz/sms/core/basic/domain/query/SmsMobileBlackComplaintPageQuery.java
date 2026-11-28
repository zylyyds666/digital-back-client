package com.shumi365.digital.biz.sms.core.basic.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.SmsMobileBlackComplaint;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "投诉黑名单分页查询")
@Data
public class SmsMobileBlackComplaintPageQuery extends AbstractPageQuery<SmsMobileBlackComplaint> {

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "备注")
    private String remark;

    @Override
    public LambdaQueryWrapper<SmsMobileBlackComplaint> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsMobileBlackComplaint> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(mobile), SmsMobileBlackComplaint::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(StrUtil.isNotBlank(remark), SmsMobileBlackComplaint::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(SmsMobileBlackComplaint::getCreateTime);

        return queryWrapper;
    }
}
