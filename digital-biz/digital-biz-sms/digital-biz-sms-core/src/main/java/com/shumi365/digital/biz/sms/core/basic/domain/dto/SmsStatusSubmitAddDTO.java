package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "添加短信提交状态码参数")
@Data
public class SmsStatusSubmitAddDTO {

    @Schema(description = "错误码")
    @NotBlank(message = "错误码不能为空")
    @Size(max = 20, message = "错误码长度不能超过20字")
    private String code;

    @Schema(description = "错误信息")
    @NotBlank(message = "错误信息不能为空")
    @Size(max = 100, message = "错误信息长度不能超过100字")
    private String message;

    @Schema(description = "解决方案")
    @Size(max = 100, message = "解决方案长度不能超过100字")
    private String solution;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(code)) {
            throw new MyException("错误码不能为空");
        }
        code = code.trim();
        if (code.length() > 20) {
            throw new MyException("错误码长度不能超过20字");
        }
        if (StrUtil.isBlank(message)) {
            throw new MyException("错误信息不能为空");
        }
        message = message.trim();
        if (message.length() > 100) {
            throw new MyException("错误信息长度不能超过100字");
        }
        if (StrUtil.isNotBlank(solution)) {
            solution = solution.trim();
            if (solution.length() > 100) {
                throw new MyException("解决方案长度不能超过100字");
            }
        }
    }
}
