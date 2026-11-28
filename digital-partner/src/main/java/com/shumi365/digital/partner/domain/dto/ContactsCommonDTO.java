package com.shumi365.digital.partner.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "通用联系人参数")
@Data
public class ContactsCommonDTO {

    @Schema(description = "联系人")
    @NotBlank(message = "联系人不能为空")
    @Size(max = 20, message = "联系人长度不能超过20字")
    private String contact;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(contact)) {
            throw new MyException("联系人不能为空");
        }
        contact = contact.trim();
        if (contact.length() > 20) {
            throw new MyException("联系人长度不能超过20字");
        }
    }
}
