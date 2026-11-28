package com.shumi365.digital.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntityVo;
import com.shumi365.digital.core.config.mybatisplus.CommonSm4CbcTypeHandler;

/**
 * @author qun
 */
@Schema(description = "反馈VO")
@Data
public class SysFeedbackVo extends BaseEntityVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户类型 1系统用户 2求职者用户 3单位用户 4院校用户")
    private Integer userType;

    @Schema(description = "反馈内容")
    private String content;

    @Schema(description = "处理状态：0未处理 1已处理")
    private Integer status;

    @Schema(description = "回复内容")
    private String answer;

    @Schema(description = "联系方式")
    private String mobile;

    @Schema(description = "联系方式")
    private String contactInformation;
}
