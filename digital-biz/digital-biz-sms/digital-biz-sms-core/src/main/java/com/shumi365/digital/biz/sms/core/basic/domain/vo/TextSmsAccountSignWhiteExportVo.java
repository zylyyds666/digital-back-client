package com.shumi365.digital.biz.sms.core.basic.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author qun
 */
@Schema(description = "文本短信账号签名白名单导出vo")
@Data
public class TextSmsAccountSignWhiteExportVo implements Serializable {
    private static final long serialVersionUID = 1L;

//    @ExcelProperty(value = "唯一标识")
//    @Schema(description = "唯一标识")
//    @TableId(type = IdType.AUTO)
//    private Long id;

    @ExcelProperty(value = "客户Id")
    @Schema(description = "客户Id")
    private Long customerId;;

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
