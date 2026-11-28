package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "添加号码归属地参数")
@Data
public class SmsMobileAttributionAddDTO {

    @Schema(description = "号段")
    @NotBlank(message = "号段不能为空")
    @Size(max = 7, message = "号段长度不能超过7字")
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    @NotNull(message = "运营商不能为空")
    private Integer operator;

    @Schema(description = "省份代码")
    @NotBlank(message = "省份代码不能为空")
    private String provinceCode;

    @Schema(description = "城市代码，非直辖市时不能为空")
    private String cityCode;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("号段不能为空");
        }
        mobile = mobile.trim();
        if (mobile.length() > 7) {
            throw new MyException("号段长度不能超过7字");
        }
        if (ObjUtil.isNull(operator)) {
            throw new MyException("运营商不能为空");
        }
        if (StrUtil.isBlank(provinceCode)) {
            throw new MyException("省份代码不能为空");
        }
    }
}
