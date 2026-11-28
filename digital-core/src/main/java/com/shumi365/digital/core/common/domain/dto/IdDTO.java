package com.shumi365.digital.core.common.domain.dto;

import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * id参数
 */
@Schema(description = "id参数")
@Data
public class IdDTO {

    @Schema(description = "id")
    @NotBlank(message = "id不能为空")
    private Long id;

    /**
     * 检测参数
     * @param entity
     */
    public static void validate(IdDTO entity) {
        if (null == entity) {
            throw new MyException("id不能为空");
        }
        if (null == entity.getId()) {
            throw new MyException("id不能为空");
        }
    }
}
