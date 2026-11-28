package com.shumi365.digital.partner.domain.dto;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "添加供应商联系人参数")
@Data
public class SupplierContactsAddDTO extends ContactsCommonDTO {

    @Schema(description = "供应商Id")
    @NotNull(message = "供应商Id不能为空")
    private Long supplierId;


    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(supplierId)) {
            throw new MyException("供应商Id不能为空");
        }

        super.validate();
    }
}
