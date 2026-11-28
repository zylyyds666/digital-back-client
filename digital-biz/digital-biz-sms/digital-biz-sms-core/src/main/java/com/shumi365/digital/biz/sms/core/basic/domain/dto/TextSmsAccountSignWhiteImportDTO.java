package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 客户账号白名单导入
 */
@Schema(description = "客户账号白名单导入")
@Data
public class TextSmsAccountSignWhiteImportDTO {


    @ExcelProperty(value = "客户Id")
    @Schema(description = "客户Id")
    private Long customerId;


    @ExcelProperty(value = "客户账号")
    @Schema(description = "客户账号")
    private String account;

    @ExcelProperty(value = "签名")
    @Schema(description = "签名")
    private String signName;

    @ExcelProperty(value = "备注")
    @Schema(description = "备注")
    private String remark;
}
