package com.shumi365.digital.statistics.sms.domain.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(description = "统计提交、成功、失败、未知数")
@Data
public class SubmissionStatisticVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "提交条数")
    private long submitCounter;

    @Schema(description = "成功条数")
    private long successCounter;

    @Schema(description = "失败条数")
    private long failCounter;

    @Schema(description = "未知条数")
    private long unknownCounter;

}
