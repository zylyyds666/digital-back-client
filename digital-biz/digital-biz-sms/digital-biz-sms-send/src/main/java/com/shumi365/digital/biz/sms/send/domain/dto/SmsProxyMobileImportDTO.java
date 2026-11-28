package com.shumi365.digital.biz.sms.send.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 代发手机号Excel导入对象
 */
@Data
@Schema(description = "代发手机号Excel导入")
public class SmsProxyMobileImportDTO {

    @ExcelProperty("手机号")
    @Schema(description = "手机号")
    private String mobile;

    @ExcelProperty("联系人")
    @Schema(description = "联系人姓名")
    private String contactName;
}
