package com.shumi365.digital.biz.sms.register.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.config.mybatisplus.CommonSm4CbcTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 通讯录联系人表
 */
@Schema(description = "通讯录联系人表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "sms_register_customer_contact", autoResultMap = true)
public class SmsRegisterCustomContact extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "所属分组ID(null=未分组)")
    private Long groupId;

    @Schema(description = "联系人姓名")
    private String contactName;

    @Schema(description = "手机号")
    @TableField(insertStrategy = FieldStrategy.IGNORED, updateStrategy = FieldStrategy.IGNORED, typeHandler = CommonSm4CbcTypeHandler.class)
    private String phone;

    @Schema(description = "公司名称")
    private String companyName;

    @Schema(description = "担任职务")
    private String position;

    @Schema(description = "QQ号")
    private String qq;

    @Schema(description = "邮箱")
    private String email;

    /**************** 非表字段 ***************************/
    @TableField(exist = false)
    @Schema(description = "所属分组名称")
    private String groupName;
}
