package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Schema(description = "数米短信修改参数")
@Data
public class SmsShumiSettingUpdateDTO implements Serializable {

    @Schema(description = "账号")
    @NotBlank(message = "账号不能为空")
    @Size(max = 100, message = "账号长度不能大于100字符")
    private String account;

    @Schema(description = "密钥")
    @NotBlank(message = "密钥不能为空")
    @Size(max = 100, message = "密钥长度不能大于100字符")
    private String secretKey;

    @Schema(description = "短信签名")
    @NotBlank(message = "短信签名不能为空")
    @Size(max = 50, message = "短信签名长度不能大于50字符")
    private String signName;

    @Schema(description = "URL地址")
    @NotBlank(message = "URL地址不能为空")
    @Size(max = 200, message = "URL地址长度不能大于200字符")
    private String url;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("账号不能为空");
        }
        if (account.length() > 100) {
            throw new MyException("账号长度不能大于100字符");
        }
        if (StrUtil.isBlank(secretKey)) {
            throw new MyException("密钥不能为空");
        }
        if (secretKey.length() > 100) {
            throw new MyException("密钥长度不能大于100字符");
        }
        if (StrUtil.isBlank(signName)) {
            throw new MyException("密钥不能为空");
        }
        if (signName.length() > 50) {
            throw new MyException("短信签名长度不能大于50字符");
        }
        if (StrUtil.isBlank(url)) {
            throw new MyException("URL地址不能为空");
        }
        if (url.length() > 200) {
            throw new MyException("URL地址长度不能大于200字符");
        }
    }
}
