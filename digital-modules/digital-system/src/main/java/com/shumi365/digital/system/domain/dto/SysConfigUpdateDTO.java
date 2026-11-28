package com.shumi365.digital.system.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotNull;

/**
 * 修改系统参数参数
 */
@Schema(description = "修改系统参数参数")
@Data
public class SysConfigUpdateDTO extends SysConfigAddDTO{

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (null == this.id) {
            throw new MyException("id不能为空");
        }
        super.validate();
    }
}
