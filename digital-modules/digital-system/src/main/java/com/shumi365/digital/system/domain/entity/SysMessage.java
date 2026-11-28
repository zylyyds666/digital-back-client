package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;

/**
 * @author qun
 */
@Schema(description = "消息表")
@Data
@TableName("sys_message")
public class SysMessage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "消息类型（1系统通知 2业务通知）")
    private String type;

    @Schema(description = "发送范围：-1部分用户 0全部用户 1系统用户 2个人用户 3单位用户 4院校用户")
    private Integer rangeType;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "状态：0正常 1关闭")
    private Integer status = DisableStatusEnum.NORMAL.getValue();
}