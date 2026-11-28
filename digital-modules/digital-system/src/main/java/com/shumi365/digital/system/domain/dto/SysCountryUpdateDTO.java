package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 修改地域参数
 */
@Schema(description = "修改国家（或地区）参数")
@Data
public class SysCountryUpdateDTO extends SysCountryAddDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        super.validate();
    }
}
