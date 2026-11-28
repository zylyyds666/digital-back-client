package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

/**
 * 修改分类参数
 */
@Schema(description = "修改分类参数")
@Data
public class SysCategoryUpdateDTO extends SysCategoryAddDTO {

    @Schema(description = "id不能为空")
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
