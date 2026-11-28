package com.shumi365.digital.statistics.sms.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 按月查询vo
 */
@Data
public class StatisticSmsAccountMonthExportVo implements Serializable {


    @ExcelProperty(value = "客户Id")
    @Schema(description = "客户Id")
    private Long customerId;

    @ExcelProperty(value = "客户名称")
    @Schema(description = "客户名称")
    private String customerName;

    @ExcelProperty(value = "客户账号")
    @Schema(description = "客户账号")
    private String account;

    @ExcelProperty(value = "客户账号名称")
    @Schema(description = "客户账号名称")
    private String accountName;

    @ExcelProperty(value = "提交条数")
    @Schema(description = "提交条数")
    private long submitCounter;

    @ExcelProperty(value = "成功条数")
    @Schema(description = "成功条数")
    private long successCounter;

    @ExcelProperty(value = "失败条数")
    @Schema(description = "失败条数")
    private long failCounter;

    @ExcelProperty(value = "统计日期")
    @Schema(description = "统计日期/年月（按天：2026-01-01，按月：2026-01）")
    private String statisticDate;


}
