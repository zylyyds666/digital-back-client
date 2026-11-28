package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加字典参数
 */
@Schema(description = "添加字典参数")
@Data
public class SysDictAddDTO {

    @Schema(description = "字典类型")
    @NotBlank(message = "字典类型不能为空")
    @Size(max = 100, message = "字典类型长度不能超过100字")
    private String dictType;

    @Schema(description = "字典名称")
    @NotBlank(message = "字典名称不能为空")
    @Size(max = 50, message = "字典名称长度不能超过50字")
    private String dictName;

    @Schema(description = "备注")
    @Size(max = 100, message = "备注长度不能超过100字")
    private String remark;

    @Schema(description = "排序值")
    private Integer sortNum;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(dictType)) {
            throw new MyException("字典类型不能为空");
        }
        if (dictType.length() > 100) {
            throw new MyException("字典类型长度不能超过100字");
        }
        if (StrUtil.isBlank(dictName)) {
            throw new MyException("字典名称不能为空");
        }
        if (dictName.length() > 50) {
            throw new MyException("字典名称长度不能超过50字");
        }
        if (StrUtil.isNotBlank(remark) && remark.length() > 100) {
            throw new MyException("备注长度不能超过100字");
        }
    }
}
