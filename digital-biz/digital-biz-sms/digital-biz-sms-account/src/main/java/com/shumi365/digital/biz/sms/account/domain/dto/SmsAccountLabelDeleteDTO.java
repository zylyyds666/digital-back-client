package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 删除账号标签参数
 */
@Schema(description = "删除账号标签参数")
@Data
public class SmsAccountLabelDeleteDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "标签")
    @NotBlank(message = "标签不能为空")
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
        label = label.trim();
    }
}
