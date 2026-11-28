package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 修改字典数据参数
 */
@Schema(description = "修改字典数据参数")
@Data
public class SysDictDataUpdateDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "字典标签")
    @NotBlank(message = "字典类型不能为空")
    private String dictLabel;

    @Schema(description = "字典键值")
    @NotBlank(message = "字典键值不能为空")
    private String dictValue;

    @Schema(description = "是否启用 0启用 1停用")
    @NotNull(message = "是否启用不能为空")
    private Integer status;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "排序值")
    private Integer sortNum;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (null == this.id) {
            throw new MyException("id不能为空");
        }
        if (StrUtil.isBlank(this.dictLabel)) {
            throw new MyException("字典标签不能为空");
        }
        if (StrUtil.isBlank(this.dictValue)) {
            throw new MyException("字典键值不能为空");
        }
        if (null == this.status) {
            throw new MyException("是否启用不能为空");
        }
    }
}
