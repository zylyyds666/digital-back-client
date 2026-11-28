package com.shumi365.digital.biz.sms.register.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 通讯录联系人Excel导出对象
 */
@Data
@Schema(description = "通讯录联系人Excel导出")
public class SmsRegisterCustomContactExportVO {

    @ExcelProperty("联系人")
    private String contactName;

    @ExcelProperty("手机号")
    private String phone;

    @ExcelProperty("公司名称")
    private String companyName;

    @ExcelProperty("担任职务")
    private String position;

    @ExcelProperty("QQ")
    private String qq;

    @ExcelProperty("邮箱")
    private String email;

    @ExcelProperty("所属分组")
    private String groupName;

    /** 分组ID，用于关联查询分组名称，不导出 */
    @com.alibaba.excel.annotation.ExcelIgnore
    private Long groupId;
}
