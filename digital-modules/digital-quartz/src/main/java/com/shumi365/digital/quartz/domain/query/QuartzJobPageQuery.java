package com.shumi365.digital.quartz.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.quartz.entity.QuartzJob;

@Schema(description = "定时任务分页查询")
@Data
public class QuartzJobPageQuery extends AbstractPageQuery<QuartzJob> {

    @Schema(description = "任务类名")
    private String jobClassName;

    @Schema(description = "cron表达式")
    private String cronExpression;

    @Schema(description = "参数")
    private String parameter;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "状态 0正常 1停止")
    private Integer status;

    @Override
    public LambdaQueryWrapper<QuartzJob> addLambdaQueryCondition() {
        LambdaQueryWrapper<QuartzJob> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(jobClassName), QuartzJob::getJobClassName, StrUtil.trim(jobClassName));
        queryWrapper.like(StrUtil.isNotBlank(cronExpression), QuartzJob::getCronExpression, StrUtil.trim(parameter));
        queryWrapper.like(StrUtil.isNotBlank(parameter), QuartzJob::getParameter, StrUtil.trim(cronExpression));
        queryWrapper.like(StrUtil.isNotBlank(description), QuartzJob::getDescription, StrUtil.trim(description));
        queryWrapper.eq(ObjUtil.isNotNull(status), QuartzJob::getStatus, status);

        queryWrapper.orderByDesc(QuartzJob::getCreateTime);

        return queryWrapper;
    }
}
