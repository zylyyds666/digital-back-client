package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 审核不通过参数
 * @author qun
 */
@Schema(description = "审核不通过参数")
@Data
public class AuditRefuseDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long[] ids;

    @Schema(description = "审核信息")
    @NotBlank(message = "审核不通过原因不能为空")
    @Size(max = 200, message = "审核不通过原因长度不能超过200")
    private String checkMessage;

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
        if (StrUtil.isBlank(checkMessage)) {
            throw new MyException("审核不通过原因不能为空");
        }
        if (checkMessage.length() > 200) {
            throw new MyException("审核不通过原因长度不能超过200");
        }
    }
}