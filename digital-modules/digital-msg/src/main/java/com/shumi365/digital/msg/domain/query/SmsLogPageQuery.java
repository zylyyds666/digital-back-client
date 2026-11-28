package com.shumi365.digital.msg.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import com.shumi365.digital.msg.domain.entity.SmsLog;

/**
 * 短信日志分页查询
 */
@Schema(description = "短信日志分页查询")
@Data
public class SmsLogPageQuery extends AbstractPageQuery<SmsLog> {

    @Schema(description = "业务类型：验证码等业务")
    private String businessType;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "短信内容")
    private String content;

    @Schema(description = "提交状态：0成功 1失败")
    private Integer submitStatus;

    @Override
    public LambdaQueryWrapper<SmsLog> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsLog> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(businessType), SmsLog::getBusinessType, businessType);
        queryWrapper.eq(StrUtil.isNotBlank(mobile), SmsLog::getMobile, SmCryptoUtil.doSm4CbcEncrypt(StrUtil.trim(mobile)));
        queryWrapper.like(ObjUtil.isNotNull(content), SmsLog::getContent, StrUtil.trim(content));
        queryWrapper.eq(ObjUtil.isNotNull(submitStatus), SmsLog::getSubmitStatus, submitStatus);


        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), SmsLog::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), SmsLog::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(SmsLog::getCreateTime);

        return queryWrapper;
    }
}
