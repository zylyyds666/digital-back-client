package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 微信小程序版本枚举
 * @author qun
 */
@Getter
public enum WxMiniAppEnvVersionEnum {

    release("release", "正式版"),

    trial("trial", "体验版"),

    develop("develop", "开发版");

    private final String value;

    private final String description;

    WxMiniAppEnvVersionEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (WxMiniAppEnvVersionEnum item : WxMiniAppEnvVersionEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的微信小程序版本：{}", value);
        }
    }
}
