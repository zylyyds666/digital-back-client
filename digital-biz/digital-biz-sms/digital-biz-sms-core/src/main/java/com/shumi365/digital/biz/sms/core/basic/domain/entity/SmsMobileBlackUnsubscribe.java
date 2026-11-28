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
@Schema(description = "退订黑名单表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_mobile_black_unsubscribe")
public class SmsMobileBlackUnsubscribe extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "唯一标识")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "备注")
    private String remark;
}