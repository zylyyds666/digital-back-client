package com.shumi365.digital.msg.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;

/**
 * @author qun
 */
@Schema(description = "短信模板")
@Data
@TableName("sms_template")
public class SmsTemplate extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "短信平台key")
    private String smsKey;

    @Schema(description = "业务类型：验证码等业务")
    private String businessType;

    @Schema(description = "短信签名")
    private String signName;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "状态  0：启用 1：禁用")
    private Integer status = DisableStatusEnum.NORMAL.getValue();
}