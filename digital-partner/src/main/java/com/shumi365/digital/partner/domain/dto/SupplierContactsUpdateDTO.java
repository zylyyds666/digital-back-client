package com.shumi365.digital.partner.domain.dto;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "修改供应商联系人参数")
@Data
public class SupplierContactsUpdateDTO extends ContactsCommonDTO {

    @Schema(description = "Id")
    @NotNull(message = "Id不能为空")
    private Long id;


    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(id)) {
            throw new MyException("Id不能为空");
        }

        super.validate();
    }
}
