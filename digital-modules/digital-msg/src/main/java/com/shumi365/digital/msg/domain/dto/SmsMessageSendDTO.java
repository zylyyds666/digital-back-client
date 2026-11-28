package com.shumi365.digital.msg.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "短信消息发送参数")
@Data
public class SmsMessageSendDTO {

    @Schema(description = "消息类型（1系统通知 2业务通知）")
    private String messageType;

    @Schema(description = "业务类型")
    private String businessType;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "用户id")
    private Long[] userIds;

    /**
     * 检测参数
     * @param
     */
    public void validate() {

    }
}
