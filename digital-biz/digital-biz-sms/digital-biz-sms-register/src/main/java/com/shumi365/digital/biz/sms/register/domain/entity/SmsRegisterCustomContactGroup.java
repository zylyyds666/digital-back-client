package com.shumi365.digital.biz.sms.register.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 通讯录联系组表（树形结构，支持多级嵌套）
 */
@Schema(description = "通讯录联系组表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_register_custom_contact_group")
public class SmsRegisterCustomContactGroup extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "父级分组ID(0=顶级分组)")
    private Long parentId;

    @Schema(description = "分组名称")
    private String groupName;

    @Schema(description = "排序号")
    private Integer sortOrder;

    /**************** 非表字段 ***************************/
    @TableField(exist = false)
    @Schema(description = "子分组列表")
    private List<SmsRegisterCustomContactGroup> children;

    @TableField(exist = false)
    @Schema(description = "该分组下的联系人数量")
    private Integer contactCount;
}
