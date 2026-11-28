package com.shumi365.digital.core.common.domain.query;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 排序 和 时间范围筛选
 */
@Data
public abstract class AbstractQuery<T> {

    @Schema(description = "开始日期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date queryStartDate;

    @Schema(description = "结束日期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date queryEndDate;

    /**
     * 生成lambda query conditions
     *
     * @return 添加条件后的QueryWrapper
     */
    public LambdaQueryWrapper<T> toLambdaQueryWrapper() {
        LambdaQueryWrapper<T> lambdaQueryWrapper = addLambdaQueryCondition();

        return lambdaQueryWrapper;
    }

    public abstract LambdaQueryWrapper<T> addLambdaQueryCondition();
}
