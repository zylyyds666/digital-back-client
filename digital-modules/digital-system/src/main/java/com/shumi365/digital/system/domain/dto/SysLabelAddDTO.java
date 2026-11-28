package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加标签参数
 */
@Schema(description = "添加标签参数")
@Data
public class SysLabelAddDTO {

    @Schema(description = "标签")
    @NotBlank(message = "标签不能为空")
    @Size(max = 20, message = "标签长度不能超过10个字符")
    private String label;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "备注")
    @Size(max = 255, message = "备注长度不能超过255个字符")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(label)) {
            throw new MyException("标签不能为空");
        }
        if ( label.length() > 20) {
            throw new MyException("标签长度不能超过20个字符");
        }
        if (StrUtil.isNotBlank(remark) && remark.length() > 255) {
            throw new MyException("备注长度不能超过255个字符");
        }
    }
}
