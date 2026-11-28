package com.shumi365.digital.msg.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "消息发送参数")
@Data
public class MessageSendDTO {

    @Schema(description = "消息类型（1系统通知 2业务通知）")
    private String messageType;

    @Schema(description = "消息标题")
    private String title;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "发送范围：-1指定用户 0全部用户 1系统用户 2个人用户 3单位用户 4院校用户")
    private Integer rangeType;

    @Schema(description = "发送指定用户id")
    private Long[] userIds;

    /**
     * 检测参数
     * @param
     */
    public void validate() {

    }
}
