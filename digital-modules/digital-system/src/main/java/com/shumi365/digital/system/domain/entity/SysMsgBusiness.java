package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.base.BaseEntity;

/**
 * @author qun
 */
@Schema(description = "消息业务类型")
@Data
@TableName("sys_msg_business")
public class SysMsgBusiness extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "业务类型：验证码等业务")
    private String businessType;

    @Schema(description = "模板类型")
    private String content;

    @Schema(description = "状态  0：启用 1：禁用")
    private Integer status = CommonConstant.STATUS_NORMAL;
}