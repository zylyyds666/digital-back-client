package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 添加字典数据参数
 */
@Schema(description = "添加字典数据参数")
@Data
public class SysDictDataAddDTO {

    @Schema(description = "字典类型")
    @NotBlank(message = "字典类型不能为空")
    private String dictType;

    @Schema(description = "字典标签")
    @NotBlank(message = "字典类型不能为空")
    @Size(max = 50, message = "字典标签长度不能超过50字")
    private String dictLabel;

    @Schema(description = "字典键值")
    @NotBlank(message = "字典类型不能为空")
    @Size(max = 100, message = "字典键值长度不能超过100字")
    private String dictValue;

    @Schema(description = "是否启用 0启用 1停用")
    @NotNull(message = "是否启用不能为空")
    private Integer status;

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
        if (StrUtil.isBlank(dictLabel)) {
            throw new MyException("字典标签不能为空");
        }
        if (dictLabel.length() > 50) {
            throw new MyException("字典标签长度不能超过50字");
        }
        if (StrUtil.isBlank(dictValue)) {
            throw new MyException("字典键值不能为空");
        }
        if (dictValue.length() > 100) {
            throw new MyException("字典键值长度不能超过100字");
        }
        if (ObjUtil.isNull(status)) {
            throw new MyException("是否启用不能为空");
        }
        if (StrUtil.isNotBlank(remark) && remark.length() > 100) {
            throw new MyException("备注长度不能超过100字");
        }
    }
}
