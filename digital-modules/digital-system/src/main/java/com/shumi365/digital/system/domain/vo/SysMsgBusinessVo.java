package com.shumi365.digital.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntityVo;

/**
 * @author qun
 */
@Schema(description = "消息业务类型")
@Data
public class SysMsgBusinessVo extends BaseEntityVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "业务类型：验证码等业务")
    private String businessType;

    @Schema(description = "模板类型")
    private String content;

    @Schema(description = "状态  0：启用 1：禁用")
    private Integer status;
}