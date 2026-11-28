package com.shumi365.digital.system.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author qun
 */
@Schema(description = "消息计数VO")
@Data
@Accessors(chain = true)
public class MessageCountVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "未读消息数")
    private long unreadCount;

}