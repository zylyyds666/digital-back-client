package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 统计日期Charts
 */
@Data
public class StatisticDateChartsVo implements Serializable {

    @Schema(description = "日期")
    private List<String> dateList;

    @Schema(description = "发送条数")
    private List<String> totalList;

    @Schema(description = "成功条数")
    private List<String> successList;

    @Schema(description = "失败条数")
    private List<String> failList;

    @Schema(description = "未知条数")
    private List<String> unknownList;

}
