package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加分类参数
 */
@Schema(description = "添加分类参数")
@Data
public class SysCategoryAddDTO {

    @Schema(description = "分类名称")
    @NotBlank(message = "分类名称不能为空")
    @Size(max = 20, message = "分类名称长度不能超过20字")
    private String name;

    @Schema(description = "状态：默认0正常 1禁用")
    private Integer status;

    @Schema(description = "排序值")
    private Integer sortNum;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(name)) {
            throw new MyException("分类名称不能为空");
        }
        if (name.length() > 20) {
            throw new MyException("分类名称长度不能超过20字");
        }
        if (ObjUtil.isNull(status)) {
            status = DisableStatusEnum.NORMAL.getValue();
        }
    }
}
