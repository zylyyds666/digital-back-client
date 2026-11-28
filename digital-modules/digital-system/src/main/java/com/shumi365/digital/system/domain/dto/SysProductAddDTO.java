package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "添加产品参数")
@Data
public class SysProductAddDTO {

    @Schema(description = "上级代码")
    @NotBlank(message = "上级代码不能为空")
    private String parentCode;

    @Schema(description = "产品代码")
    @NotBlank(message = "产品代码不能为空")
    @Size(max = 40, message = "产品代码长度不能超过40字")
    private String productCode;

    @Schema(description = "产品名称")
    @NotBlank(message = "产品名称不能为空")
    @Size(max = 40, message = "产品名称长度不能超过40字")
    private String productName;

    @Schema(description = "排序")
    private Integer sortNum;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(parentCode)) {
            throw new MyException("上级代码不能为空");
        }
        parentCode = parentCode.trim();
        if (StrUtil.isBlank(parentCode)) {
            throw new MyException("产品代码不能为空");
        }
        parentCode = parentCode.trim();
        if (parentCode.length() > 40) {
            throw new MyException("产品代码长度不能超过40字");
        }
        if (StrUtil.isBlank(productName)) {
            throw new MyException("产品名称不能为空");
        }
        productName = productName.trim();
        if (productName.length() > 40) {
            throw new MyException("产品名称长度不能超过40字");
        }
    }
}
