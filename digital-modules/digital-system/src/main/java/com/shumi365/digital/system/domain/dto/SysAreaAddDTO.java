package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加地域参数
 */
@Schema(description = "添加地域参数")
@Data
public class SysAreaAddDTO {

    @Schema(description = "上级编码")
    @NotBlank(message = "上级编码不能为空")
    private String parentCode;

    @Schema(description = "地域编码")
    @NotBlank(message = "地域编码不能为空")
    @Size(max = 40, message = "地域编码长度不能超过40字")
    private String areaCode;

    @Schema(description = "地域名称")
    @NotBlank(message = "地域名称不能为空")
    @Size(max = 40, message = "地域名称长度不能超过40字")
    private String areaName;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(parentCode)) {
            throw new MyException("上级编码不能为空");
        }
        parentCode = parentCode.trim();
        if (StrUtil.isBlank(areaCode)) {
            throw new MyException("地域编码不能为空");
        }
        areaCode = areaCode.trim();
        if (areaCode.length() > 40) {
            throw new MyException("地域编码长度不能超过40字");
        }
        if (StrUtil.isBlank(areaName)) {
            throw new MyException("地域名称不能为空");
        }
        areaName = areaName.trim();
        if (areaName.length() > 40) {
            throw new MyException("地域名称长度不能超过40字");
        }
    }
}
