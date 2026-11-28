package com.shumi365.digital.partner.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseIdAutoEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author qun
 */
@Schema(description = "供应商联系人表")
@Accessors(chain = true)
@Data
@TableName("p_supplier_contacts")
public class SupplierContacts extends BaseIdAutoEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "供应商Id")
    private Long supplierId;

    @Schema(description = "联系人")
    private String contact;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;
}