package com.shumi365.digital.partner.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseNoIdEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author qun
 */
@Schema(description = "供应商配置表")
@Accessors(chain = true)
@Data
@TableName("p_supplier_config")
public class SupplierConfig extends BaseNoIdEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "供应商Id")
    @TableId
    private Long supplierId;

    @Schema(description = "是否免审：0-否 1-是")
    private Integer auditType;
}