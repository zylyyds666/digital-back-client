package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 客户号码白名单导入
 */
@Schema(description = "客户号码白名单导入")
@Data
public class TextSmsAccountMobileWhiteImportDTO {

    @ExcelProperty(value = "客户Id")
    @Schema(description = "客户Id")
    private Long customerId;;

    @ExcelProperty(value = "客户账号")
    @Schema(description = "客户账号")
    private String account;

    @ExcelProperty(value = "手机号")
    @Schema(description = "手机号")
    private String mobile;

    @ExcelProperty(value = "备注")
    @Schema(description = "备注")
    private String remark;
}
