package com.shumi365.digital.biz.sms.send.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 代发手机号表
 */
@Schema(description = "代发手机号")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "sms_proxy_mobile")
public class SmsProxyMobile extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "联系人")
    private String contactName;

    @Schema(description = "号码来源: MANUAL-手动添加, CONTACT_BOOK-通讯录, FILE_IMPORT-导入, VARIABLE_FILE-变量导入")
    private String source;

    @TableField(exist = false)
    @Schema(description = "号码来源中文")
    private String sourceName;

    @Schema(description = "唯一标识(外部系统ID等)")
    private Long uniqueKey;

    @Schema(description = "状态: VALID-有效, INVALID-无效, DUPLICATE-重复")
    private String status;

    @TableField(exist = false)
    @Schema(description = "状态中文")
    private String statusName;

    @Schema(description = "变量内容(JSON格式，模板导入时使用)")
    private String variableContent;
}
