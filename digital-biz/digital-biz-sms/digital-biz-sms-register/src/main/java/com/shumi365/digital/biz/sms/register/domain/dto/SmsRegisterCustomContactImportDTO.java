package com.shumi365.digital.biz.sms.register.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 通讯录联系人Excel导入对象
 */
@Data
@Schema(description = "通讯录联系人Excel导入")
public class SmsRegisterCustomContactImportDTO {

    @ExcelProperty("联系人")
    @Schema(description = "联系人姓名")
    private String contactName;

    @ExcelProperty("手机号")
    @Schema(description = "手机号")
    private String phone;

    @ExcelProperty("公司名称")
    @Schema(description = "公司名称")
    private String companyName;

    @ExcelProperty("担任职务")
    @Schema(description = "担任职务")
    private String position;

    @ExcelProperty("QQ")
    @Schema(description = "QQ号")
    private String qq;

    @ExcelProperty("邮箱")
    @Schema(description = "邮箱")
    private String email;
}
