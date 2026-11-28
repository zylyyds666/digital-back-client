package com.shumi365.digital.biz.sms.core.basic.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdDeleteEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "号段表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_mobile_range")
public class SmsMobileRange extends BaseNoIdDeleteEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "号段")
    @TableId
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;
}