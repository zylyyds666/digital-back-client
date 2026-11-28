package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "单位端合作伙伴修改参数")
@Data
public class UnitPartnerUpdateDTO  extends UnitPartnerAddDTO {
    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    public void validate() {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }



        super.validate();
    }
}
