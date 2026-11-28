package com.shumi365.digital.biz.sms.send.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 代发手机号-各状态数量统计
 */
@Data
@Schema(description = "代发手机号-各状态数量统计")
public class SmsProxyMobileCountVO {

    @Schema(description = "批次唯一标识")
    private Long uniqueKey;

    @Schema(description = "有效号码数量")
    private Long validCount;

    @Schema(description = "无效号码数量")
    private Long invalidCount;

    @Schema(description = "重复号码数量")
    private Long duplicateCount;

    @Schema(description = "总号码数量")
    private Long totalCount;

    @Schema(description = "变量列数")
    private Integer variableColumnCount;

    @Schema(description = "变量内容警告信息（如包含非法字符）")
    private String warningMessage;
}
