package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;

/**
 * @author qun
 */
@Schema(description = "消息设置表")
@Accessors(chain = true)
@Data
@TableName("sys_message_setting")
public class SysMessageSetting extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "消息类型")
    private String messageType;

    @Schema(description = "状态：0开启，1关闭")
    private Integer status = DisableStatusEnum.NORMAL.getValue();
}