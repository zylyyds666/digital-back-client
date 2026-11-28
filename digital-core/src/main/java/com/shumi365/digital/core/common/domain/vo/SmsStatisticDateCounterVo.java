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
public class SmsStatisticDateCounterVo implements Serializable {

    @Schema(description = "统计日期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date statisticDate;

    @Schema(description = "提交条数")
    private long totalCounter;

    @Schema(description = "成功条数")
    private long successCounter;

    @Schema(description = "失败条数")
    private long failCounter;
}
