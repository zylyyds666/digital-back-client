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
@Schema(description = "短信回执状态码表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_status_receipt")
public class SmsStatusReceipt extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "唯一标识")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "平台：0-系统 1-运营商 2-供应商")
    private Integer platform;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "运营商：0-三网 1-移动 2-联通 3-电信")
    private Integer operator;

    @Schema(description = "错误码")
    private String code;

    @Schema(description = "错误信息")
    private String message;

    @Schema(description = "解决方案")
    private String solution;

    @Schema(description = "分类错误码")
    private String categoryCode;
}