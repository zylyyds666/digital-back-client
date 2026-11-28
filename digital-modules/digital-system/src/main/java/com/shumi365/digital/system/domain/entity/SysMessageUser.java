package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;

/**
 * @author qun
 */
@Schema(description = "消息用户表")
@Accessors(chain = true)
@Data
@TableName("sys_message_user")
public class SysMessageUser extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "消息id")
    private Long messageId;

    @Schema(description = "是否已读：0否1是")
    private Integer readFlag = YesOrNoStatusEnum.NO.getValue();

    @Schema(description = "状态：0正常，1删除（回收站）")
    private Integer status = YesOrNoStatusEnum.NO.getValue();
}