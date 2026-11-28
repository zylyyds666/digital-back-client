package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加账号标签参数
 */
@Schema(description = "添加账号标签参数")
@Data
public class SmsAccountLabelAddDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "标签")
    @Size(max = 10, message = "标签长度不能超过10字")
    private String label;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("账号不能为空");
        }
        if (StrUtil.isBlank(label)) {
            throw new MyException("标签不能为空");
        }
        if (label.trim().length() > 10) {
            throw new MyException("标签长度不能超过10字");
        }
        label = label.trim();
    }
}
