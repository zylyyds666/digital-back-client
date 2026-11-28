package com.shumi365.digital.msg.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

@Schema(description = "模板消息发送参数")
@Data
public class TemplateMessageSendDTO {

    @Schema(description = "消息模板")
    private String messageTemplate;

    @Schema(description = "发送目的用户ids")
    private Long[] sendToUserIds;

    @Schema(description = "发送目的单位ids")
    private Long[] sendToUnitIds;

    @Schema(description = "发送目的院校ids")
    private Long[] sendToUniversityIds;

    @Schema(description = "内容参数Map")
    private Map<String, String> paramsMap;

    /**
     * 检测参数
     * @param
     */
    public void validate() {

    }
}
