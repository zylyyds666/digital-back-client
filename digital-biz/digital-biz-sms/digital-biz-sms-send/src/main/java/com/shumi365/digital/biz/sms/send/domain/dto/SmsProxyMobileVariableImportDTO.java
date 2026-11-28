package com.shumi365.digital.biz.sms.send.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

/**
 * 代发手机号-模板变量Excel导入对象
 * <p>
 * Excel格式：手机号 | 联系人 | 变量1 | 变量2 | 变量3 ...
 * 变量列使用 @ExcelProperty(index) 按索引动态读取
 */
@Data
@Schema(description = "代发手机号模板变量导入")
public class SmsProxyMobileVariableImportDTO {

    @ExcelProperty("手机号")
    @Schema(description = "手机号")
    private String mobile;

    /**
     * 动态读取第2列及之后的变量列，key为列标题(如"变量1")，value为单元格值
     */
    @ExcelProperty(index = 1)
    @Schema(description = "变量列数据")
    private Map<Integer, String> variables;
}
