package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "添加验证码参数")
@Data
public class SmsKeyPinAddDTO {

    @Schema(description = "关键字")
    @NotBlank(message = "关键字不能为空")
    @Size(max = 20, message = "关键字长度不能超过20字")
    private String keyword;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(keyword)) {
            throw new MyException("关键字不能为空");
        }
        keyword = keyword.trim();
        if (keyword.length() > 20) {
            throw new MyException("关键字长度不能超过20字");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }

    }
}
