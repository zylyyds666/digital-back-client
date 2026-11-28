package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 修改接口账号参数
 */
@Schema(description = "修改接口账号")
@Data
public class SmsAccountUpdateDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "账号名称")
    @NotBlank(message = "账号名称不能为空")
    @Size(max = 30, message = "账号名称长度不能超过30字")
    private String accountName;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("接口账号不能为空");
        }
        if (StrUtil.isBlank(accountName)) {
            throw new MyException("账号名称不能为空");
        }
        if (accountName.length() > 30) {
            throw new MyException("账号名称长度不能超过30字");
        }
    }
}
