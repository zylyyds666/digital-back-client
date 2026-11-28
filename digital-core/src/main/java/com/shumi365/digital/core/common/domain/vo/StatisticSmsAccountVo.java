package com.shumi365.digital.core.common.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 按月查询vo
 */
@Data
public class StatisticSmsAccountVo implements Serializable {

    @Schema(description = "短信产品类型")
    private String productType;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "提交条数")
    private long submitCounter;

    @Schema(description = "成功条数")
    private long successCounter;

    @Schema(description = "失败条数")
    private long failCounter;

    @Schema(description = "统计日期/年月（按天：2026-01-01，按月：2026-01）")
    private String statisticDate;

    @Schema(description = "客户账号名称")
    private String accountName;

    @Schema(description = "客户名称")
    private String customerName;

}
