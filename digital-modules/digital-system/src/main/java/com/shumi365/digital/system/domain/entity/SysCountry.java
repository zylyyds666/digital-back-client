package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "国家（或地区）表")
@Data
@TableName("sys_country")
public class SysCountry extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "国家(或地区)英文名")
    private String country;

    @Schema(description = "国家(或地区)中文名")
    private String countryChn;

    @Schema(description = "国际域名缩写(代号)")
    private String countryAbbr;

    @Schema(description = "国家(或地区)码(电话代码)")
    private String countryCode;
}