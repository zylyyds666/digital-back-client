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
@Schema(description = "号码归属地表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_mobile_attribution")
public class SmsMobileAttribution extends BaseNoIdDeleteEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "号段")
    @TableId
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;

    @Schema(description = "省份")
    private String province;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "城市代码")
    private String cityCode;
}