package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.enums.WxMiniAppTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Schema(description = "微信公众号配置修改参数")
@Data
public class WxOfficialAccountsUpdateDTO implements Serializable {
    @Schema(description = "微信小程序类型：person个人，unit单位 university院校 officialAccounts微信公众号")
    private String wxMiniAppType;

    @Schema(description = "微信公众号唯一凭证，即 AppID，可在「微信公众平台 - 开发设置-基本配置-公众开发信息」页中获得")
    @NotBlank(message = "微信公众号唯一凭证不能为空")
    @Size(max = 100, message = "微信公众号唯一凭证长度不能超过100个字符")
    private String appid;

    @Schema(description = "微信公众号唯一凭证密钥，即 AppSecret，获取方式同 appid")
    @NotBlank(message = "微信公众号唯一凭证密钥不能为空")
    @Size(max = 100, message = "微信公众号唯一凭证密钥长度不能超过100个字符")
    private String secret;


    /**
     * 检测参数
     *
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(wxMiniAppType)) {
            throw new MyException("微信公众号类型不能为空");
        }
        WxMiniAppTypeEnum.validate(wxMiniAppType);
        if (StrUtil.isBlank(appid)) {
            throw new MyException("微信公众号唯一凭证不能为空");
        }
        if (appid.length() > 100) {
            throw new MyException("微信公众号唯一凭证长度不能超过100个字符");
        }
        if (StrUtil.isBlank(secret)) {
            throw new MyException("微信公众号唯一凭证密钥不能为空");
        }
        if (secret.length() > 100) {
            throw new MyException("微信公众号唯一凭证密钥长度不能超过100个字符");
        }

    }
}
