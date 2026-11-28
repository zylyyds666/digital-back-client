package com.shumi365.digital.partner.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseIdAutoEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Schema(description = "公司表")
@Data
@TableName("p_company")
public class Company extends BaseIdAutoEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "公司名称")
    private String companyName;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @Schema(description = "联系人")
    private String contact;

    @Schema(description = "联系电话")
    private String telephone;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "备注")
    private String remark;
}