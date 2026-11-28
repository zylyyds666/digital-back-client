package com.shumi365.digital.core.common.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 通道按月查询vo
 */
@Data
public class StatisticSmsGatewayVo  implements Serializable {

    @Schema(description = "短信产品类型")
    private String productType;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "发送条数")
    private long sendCounter;

    @Schema(description = "成功条数")
    private long successCounter;

    @Schema(description = "失败条数")
    private long failCounter;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "通道名称")
    private String gatewayName;

    @Schema(description = "统计日期/年月（按天：2026-01-01，按月：2026-01）")
    private String statisticDate;
}
