package com.shumi365.digital.biz.sms.account.domain.entity;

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
@Schema(description = "短信账号表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_account")
public class SmsAccount extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    @TableId
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "账号名称")
    private String accountName;

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "业务类型：字典")
    private String businessType;

    @Schema(description = "协议类型：cmpp2.0/http")
    private String protocolType;

    @Schema(description = "状态：0-启用 1-禁用")
    private Integer status;

    @Schema(description = "路由id")
    private Long routerId;


    /**************** 非表字段 ***************************/
    @TableField(exist = false)
    @Schema(description = "业务类型名称")
    private String businessTypeName;

    @TableField(exist = false)
    @Schema(description = "客户名称")
    private String customerName;

    @TableField(exist = false)
    @Schema(description = "销售名称")
    private String salesmanName;

    @Schema(description = "产品名称")
    @TableField(exist = false)
    private String productCodeName;

}
