package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "添加退订黑名单参数")
@Data
public class SmsMobileBlackUnsubscribeAddDTO {

    @Schema(description = "手机号")
    @NotBlank(message = "手机号不能为空")
    @Size(max = 11, message = "手机号长度不能超过11字")
    private String mobile;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("手机号不能为空");
        }
        mobile = mobile.trim();
        if (mobile.length() > 11) {
            throw new MyException("手机号长度不能超过11字");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }
    }
}
