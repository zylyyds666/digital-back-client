package com.shumi365.digital.partner.domain.dto;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "添加客户联系人参数")
@Data
public class CustomerContactsAddDTO extends ContactsCommonDTO {

    @Schema(description = "客户Id")
    @NotNull(message = "客户Id不能为空")
    private Long customerId;

    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(customerId)) {
            throw new MyException("客户Id不能为空");
        }

        super.validate();
    }
}
