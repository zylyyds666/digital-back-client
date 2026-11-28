package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "添加号段参数")
@Data
public class SmsMobileRangeAddDTO {

    @Schema(description = "号段")
    @NotBlank(message = "号段不能为空")
    @Size(max = 4, message = "号段长度不能超过4字")
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    @NotNull(message = "运营商不能为空")
    private Integer operator;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("号段不能为空");
        }
        mobile = mobile.trim();
        if (mobile.length() > 4) {
            throw new MyException("号段长度不能超过4字");
        }
        if (ObjUtil.isNull(operator)) {
            throw new MyException("运营商不能为空");
        }
    }
}
