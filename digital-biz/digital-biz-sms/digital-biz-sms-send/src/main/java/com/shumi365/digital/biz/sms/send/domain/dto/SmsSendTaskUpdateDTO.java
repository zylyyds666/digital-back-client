package com.shumi365.digital.biz.sms.send.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "短信群发任务修改参数")
@Data
public class SmsSendTaskUpdateDTO {

    @Schema(description = "任务ID")
    @NotNull(message = "任务ID不能为空")
    private Long id;

    @Schema(description = "任务标题")
    private String title;

    @Schema(description = "备注")
    private String remark;
}
