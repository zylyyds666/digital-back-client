package com.shumi365.digital.core.common.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 统计日期Charts
 */
@Data
public class SmsStatisticDateMonthCounterVo implements Serializable {

    @Schema(description = "统计日期/年月（按天：2026-01-01，按月：2026-01）")
    private String statisticDate;

    @Schema(description = "提交条数")
    private long totalCounter;

    @Schema(description = "成功条数")
    private long successCounter;

    @Schema(description = "失败条数")
    private long failCounter;
}
