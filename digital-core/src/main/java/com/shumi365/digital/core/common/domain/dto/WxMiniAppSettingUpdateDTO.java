package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.enums.WxMiniAppEnvVersionEnum;
import com.shumi365.digital.core.common.enums.WxMiniAppTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Schema(description = "微信小程序配置修改参数")
@Data
public class WxMiniAppSettingUpdateDTO implements Serializable {

    @Schema(description = "微信小程序类型：person个人，unit单位 university院校")
    private String wxMiniAppType;

    @Schema(description = "小程序唯一凭证，即 AppID，可在「微信公众平台 - 设置 - 开发设置」页中获得。（需要已经成为开发者，且账号没有异常状态）")
    @NotBlank(message = "小程序唯一凭证不能为空")
    @Size(max = 100, message = "小程序唯一凭证长度不能超过100个字符")
    private String appid;

    @Schema(description = "小程序唯一凭证密钥，即 AppSecret，获取方式同 appid")
    @NotBlank(message = "小程序唯一凭证密钥不能为空")
    @Size(max = 100, message = "小程序唯一凭证密钥长度不能超过100个字符")
    private String secret;

    @Schema(description = "默认是主页，页面 page，例如 pages/index/index，根路径前不要填加 /，不能携带参数（参数请放在scene字段里），如果不填写这个字段，默认跳主页面。")
    private String page;

    @Schema(description = "默认是true，检查page 是否存在，为 true 时 page 必须是已经发布的小程序存在的页面（否则报错）；为 false 时允许小程序未发布或者 page 不存在， 但page 有数量上限（60000个）请勿滥用。")
    private boolean checkPath;

    @Schema(description = "要打开的小程序版本。正式版为 \"release\"，体验版为 \"trial\"，开发版为 \"develop\"。默认是正式版。")
    private String envVersion;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(wxMiniAppType)) {
            throw new MyException("微信小程序类型不能为空");
        }
        WxMiniAppTypeEnum.validate(wxMiniAppType);
        if (StrUtil.isBlank(appid)) {
            throw new MyException("小程序唯一凭证不能为空");
        }
        if (appid.length() > 100) {
            throw new MyException("小程序唯一凭证长度不能超过100个字符");
        }
        if (StrUtil.isBlank(secret)) {
            throw new MyException("小程序唯一凭证密钥不能为空");
        }
        if (secret.length() > 100) {
            throw new MyException("小程序唯一凭证密钥长度不能超过100个字符");
        }
        if (StrUtil.isBlank(envVersion)) {
            throw new MyException("小程序版本不能为空");
        }
        WxMiniAppEnvVersionEnum.validate(envVersion);
    }
}
