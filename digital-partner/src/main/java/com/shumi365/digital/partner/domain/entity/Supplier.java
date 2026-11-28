package com.shumi365.digital.partner.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author qun
 */
@Schema(description = "供应商表")
@Data
@TableName("p_supplier")
public class Supplier extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @Schema(description = "行业分类")
    private String industry;

    @Schema(description = "注册地址")
    private String registeredAddress;

    @Schema(description = "办公地址")
    private String officeAddress;

    @Schema(description = "证件")
    private String papers;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "状态：0-待审核 1-通过 2-禁用")
    private Integer status = 0;

    @Schema(description = "审核状态：0-待审核 1-通过 2-驳回")
    private Integer checkStatus = 0;

    @Schema(description = "审核人")
    private Long checkBy;

    @Schema(description = "审核时间")
    private Date checkTime;

    @Schema(description = "审核信息")
    private String checkMessage;

    @Schema(description = "主账号")
    private String mainAccount;

    @Schema(description = "销售")
    private String salesman;

    @Schema(description = "销售id")
    private Long salesmanId;


    @TableField(exist = false)
    @Schema(description = "销售")
    private String salesmanName;

    @TableField(exist = false)
    @Schema(description = "创建人")
    private String createByName;
}
