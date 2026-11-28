package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.ConfigTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加系统参数参数
 */
@Schema(description = "添加系统参数参数")
@Data
public class SysConfigAddDTO {

    @Schema(description = "参数名称")
    @NotBlank(message = "参数名称不能为空")
    private String configName;

    @Schema(description = "参数键名")
    @NotBlank(message = "参数键名不能为空")
    private String configKey;

    @Schema(description = "参数键值")
    @NotBlank(message = "参数键值不能为空")
    private String configValue;

    @Schema(description = "系统内置：Y是 N否")
    @NotBlank(message = "系统内置不能为空")
    private String configType;

    @Schema(description = "备注")
    @Size(max = 200, message = "备注不能超过200个字符")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(this.configName)) {
            throw new MyException("参数名称不能为空");
        }
        if (StrUtil.isBlank(this.configKey)) {
            throw new MyException("参数键名不能为空");
        }
        if (StrUtil.isBlank(this.configValue)) {
            throw new MyException("参数键值不能为空");
        }
        if (StrUtil.isBlank(this.configType)) {
            throw new MyException("系统内置不能为空");
        }
        ConfigTypeEnum.validate(this.configType);
        if (StrUtil.isNotBlank(remark) && remark.length() > 200) {
            throw new MyException("备注不能超过200个字符");
        }
    }
}
