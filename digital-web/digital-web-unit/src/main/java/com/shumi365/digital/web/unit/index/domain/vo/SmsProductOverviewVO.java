package com.shumi365.digital.web.unit.index.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "SMS产品概览统计")
public class SmsProductOverviewVO {


    @Schema(description = "账号数")
    private Long accountCount;

    @Schema(description = "已创建模板数")
    private Long templateCount;

    @Schema(description = "已创建签名数")
    private Long signCount;
}
