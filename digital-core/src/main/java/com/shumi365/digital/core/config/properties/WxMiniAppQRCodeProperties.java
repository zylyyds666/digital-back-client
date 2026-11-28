package com.shumi365.digital.core.config.properties;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.domain.vo.WxMiniAppQRCode;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * 微信小程序获取小程序码配置
 * @author qun
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "wx.miniapp.qrcode")
public class WxMiniAppQRCodeProperties {

    @Schema(description ="不同场景下的二维码参数")
    private Map<String, WxMiniAppQRCode> map = new HashMap<>();

    /**
     * 获取微信小程序码配置
     * @param qrCodeType
     * @return
     */
    public WxMiniAppQRCode getWxMiniAppQRCodeByType(String qrCodeType) {
        if (StrUtil.isBlank(qrCodeType)) {
            throw new MyException("微信小程序码类型为空");
        }

        WxMiniAppQRCode WxMiniAppQRCode = map.get(qrCodeType);
        if (null == WxMiniAppQRCode) {
            throw new MyException("微信小程序码类型不存在：", qrCodeType);
        }

        return WxMiniAppQRCode;
    }
}
