package com.shumi365.digital.biz.sms.core.basic.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "短信状态码分类表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_status_category")
public class SmsStatusCategory extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "唯一标识")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "错误码")
    private String code;

    @Schema(description = "错误信息")
    private String message;

    @Schema(description = "解决方案")
    private String solution;
}