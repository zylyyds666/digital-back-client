package com.shumi365.digital.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.base.BaseEntityVo;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;

/**
 * @author qun
 */
@Schema(description = "消息设置VO")
@Accessors(chain = true)
@Data
@TableName("sys_message_user")
public class SysMessageSettingVo extends BaseEntityVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "消息类型")
    private String messageType;

    @Schema(description = "状态：0开启，1关闭")
    private Integer status = YesOrNoStatusEnum.YES.getValue();
}