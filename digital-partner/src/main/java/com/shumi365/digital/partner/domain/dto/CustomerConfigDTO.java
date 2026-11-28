package com.shumi365.digital.partner.domain.dto;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "添加/修改客户配置参数")
@Data
public class CustomerConfigDTO {

    @Schema(description = "客户Id")
    @NotNull(message = "客户Id不能为空")
    private Long customerId;

    @Schema(description = "是否免审：0-否 1-是")
    private Integer auditType = 0;

    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(customerId)) {
            throw new MyException("客户Id不能为空");
        }

        if (ObjUtil.isNull(auditType)) {
            auditType = 0;
        }
    }
}
