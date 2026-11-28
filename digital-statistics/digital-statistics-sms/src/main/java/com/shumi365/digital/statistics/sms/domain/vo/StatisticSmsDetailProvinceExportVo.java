package com.shumi365.digital.statistics.sms.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Schema(description = "短信明细省份统计导出vo")
@Data
public class StatisticSmsDetailProvinceExportVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "客户Id")
    @Schema(description = "客户Id")
    private Long customerId;

    @ExcelProperty(value = "客户Id")
    @Schema(description = "客户名称")
    private String customerName;

    @ExcelProperty(value = "客户账号")
    @Schema(description = "客户账号")
    private String account;

    @ExcelProperty(value = "客户账号名称")
    @Schema(description = "客户账号名称")
    private String accountName;

    @ExcelProperty(value = "供应商ID")
    @Schema(description = "供应商ID")
    private Long supplierId;

    @ExcelProperty(value = "供应商名称")
    @Schema(description = "供应商名称")
    private String supplierName;

    @ExcelProperty(value = "通道编号")
    @Schema(description = "通道编号")
    private String gateway;

    @ExcelProperty(value = "通道名称")
    @Schema(description = "通道名称")
    private String gatewayName;

    @ExcelProperty(value = "省份代码")
    @Schema(description = "省份代码")
    private String provinceCode;

    @ExcelProperty(value = "省份名称")
    @Schema(description = "省份名称")
    private String provinceCodeName;

    @ExcelProperty(value = "发送条数")
    @Schema(description = "发送条数")
    private long sendCounter;

    @ExcelProperty(value = "成功条数")
    @Schema(description = "成功条数")
    private long successCounter;

    @ExcelProperty(value = "失败条数")
    @Schema(description = "失败条数")
    private long failCounter;

    @ExcelProperty(value = "统计日期")
    @Schema(description = "统计日期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date statisticDate;


}
