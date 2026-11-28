package com.shumi365.digital.statistics.sms.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Schema(description = "短信明细运营商统计")
@Data
public class StatisticSmsDetailOperatorExportVo implements Serializable {
    private static final long serialVersionUID = 1L;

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


    @ExcelIgnore
    @Schema(description = "运营商：0-未知 1-移动 2-联通 3-电信")
    private Integer operator;

    @ExcelProperty(value = "运营商")
    @Schema(description = "运营商：0-未知 1-移动 2-联通 3-电信")
    private String operatorName;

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

    // 手动赋值的方法（导出前调用）
    public void setOperatorNameByOperator() {
        switch (this.operator) {
            case 1:
                this.operatorName = "移动";
                break;
            case 2:
                this.operatorName = "联通";
                break;
            case 3:
                this.operatorName = "电信";
                break;
            default:
                this.operatorName = "未知";
                break;
        }
    }
}
