package com.shumi365.digital.core.config.properties;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.domain.vo.WxMiniAppSetting;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * 微信小程序配置
 * @author qun
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "wx.miniapp.setting")
public class WxMiniAppProperties {

    private Map<String, WxMiniAppSetting> map = new HashMap<>();

    /**
     * 获取微信小程序配置
     * @param wxMiniAppType
     * @return
     */
    public WxMiniAppSetting getWxMiniAppSettingByType(String wxMiniAppType) {
        if (StrUtil.isBlank(wxMiniAppType)) {
            throw new MyException("微信小程序类型为空");
        }

        WxMiniAppSetting wxMiniAppSetting = map.get(wxMiniAppType);
        if (null == wxMiniAppSetting) {
            throw new MyException("微信小程序类型不存在：", wxMiniAppType);
        }

        return wxMiniAppSetting;
    }
}
