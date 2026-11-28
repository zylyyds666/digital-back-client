package com.shumi365.digital.statistics.sms.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Schema(description = "短信明细省份统计")
@Data
@TableName(value="statistic_sms_detail_province")
public class StatisticSmsDetailProvince implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "唯一标识")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "短信产品类型")
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "发送条数")
    private long sendCounter;

    @Schema(description = "成功条数")
    private long successCounter;

    @Schema(description = "失败条数")
    private long failCounter;

    @Schema(description = "未知条数")
    private long unknownCounter;

    @Schema(description = "统计日期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date statisticDate;

    @Schema(description = "创建时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(description = "更新时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;


    /****************************字段翻译******************************/
    @Schema(description = "省份名称")
    @TableField(exist = false)
    private String provinceCodeName;

    @TableField(exist = false)
    @Schema(description = "供应商名称")
    private String supplierName;

    @TableField(exist = false)
    @Schema(description = "通道名称")
    private String gatewayName;

    @TableField(exist = false)
    @Schema(description = "客户名称")
    private String customerName;

    @TableField(exist = false)
    @Schema(description = "账号名称")
    private String accountName;
}
