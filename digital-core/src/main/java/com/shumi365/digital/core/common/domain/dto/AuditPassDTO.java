package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.ArrayUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * 审核通过参数
 * @author qun
 */
@Schema(description = "审核通过参数")
@Data
@Accessors(chain = true)
public class AuditPassDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long[] ids;

    @Schema(description = "审核人")
    @Hidden
    private Long checkBy;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
    }
}