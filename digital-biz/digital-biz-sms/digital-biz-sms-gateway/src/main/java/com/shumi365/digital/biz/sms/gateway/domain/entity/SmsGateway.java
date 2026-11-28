package com.shumi365.digital.biz.sms.gateway.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author qun
 */
@Schema(description = "通道管理表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_gateway")
public class SmsGateway extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "通道编号")
    @TableId
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道名称")
    private String gatewayName;

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "业务类型：字典")
    private String businessType;

    @Schema(description = "协议类型：cmpp2.0/cmpp3.0/sgip/smgp/http")
    private String protocolType;

    @Schema(description = "状态：0-启用 1-禁用")
    private Integer status;

    @Schema(description = "说明")
    private String remark;

    /*******************非表字段***************************/
    @TableField(exist = false)
    @Schema(description = "业务类型名称")
    private String businessTypeName;

    @TableField(exist = false)
    @Schema(description = "供应商名称")
    private String supplierName;

    @TableField(exist = false)
    @Schema(description = "采购名称")
    private String salesmanName;

    @Schema(description = "产品名称")
    @TableField(exist = false)
    private String productCodeName;
}
