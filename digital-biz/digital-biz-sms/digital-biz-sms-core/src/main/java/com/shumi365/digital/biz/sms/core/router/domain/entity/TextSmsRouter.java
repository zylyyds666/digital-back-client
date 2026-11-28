package com.shumi365.digital.biz.sms.core.router.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseIdAutoEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "文本短信路由表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value="text_sms_router")
public class TextSmsRouter extends BaseIdAutoEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "路由名称")
    private String routerName;

    @Schema(description = "是否默认：0-否 1-是")
    private int defaultFlag;

    @Schema(description = "业务类型：字典business_ype")
    private String businessType;

    @Schema(description = "描述")
    private String remark;

    @TableField(exist = false)
    @Schema(description = "业务类型名称")
    private String businessTypeName;

    @TableField(exist = false)
    @Schema(description = "客户账号数量")
    private long accountCount;

    @TableField(exist = false)
    @Schema(description = "策略数")
    private long strategyCount;
}
