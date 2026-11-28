package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "文本短信账号签名白名单新增参数")
@Data
public class TextSmsAccountSignWhiteAddDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "签名")
    @NotBlank(message = "签名不能为空")
    @Size(max = 20, message = "签名长度不能超过20字")
    private String signName;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("账号不能为空");
        }
        if (StrUtil.isBlank(signName)) {
            throw new MyException("签名不能为空");
        }
        signName = signName.trim();
        if (signName.length() > 20) {
            throw new MyException("签名长度不能超过20字");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }
    }
}
