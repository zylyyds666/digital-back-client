package com.shumi365.digital.quartz.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.base.BaseEntity;

@Schema(description = "定时任务")
@Data
@TableName("sys_quartz_job")
public class QuartzJob extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "任务类名")
    private String jobClassName;

    @Schema(description = "cron表达式")
    private String cronExpression;

    @Schema(description = "参数")
    private String parameter;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "状态 0正常 1停止")
    private Integer status = CommonConstant.STATUS_NORMAL;
}
