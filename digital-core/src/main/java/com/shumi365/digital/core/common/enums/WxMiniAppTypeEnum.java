package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 微信小程序类型枚举
 *
 * @author qun
 */
@Getter
public enum WxMiniAppTypeEnum {

    unit("unit", ConfigCategoryEnum.WECHAT_MINI_PROGRAM_UNIT.getValue(), "单位端微信小程序"),

    university("university", ConfigCategoryEnum.WECHAT_MINI_PROGRAM_UNIVERSITY.getValue(), "院校端微信小程序"),

    officialAccounts("officialAccounts", ConfigCategoryEnum.WECHAT_OFFICIAL_ACCOUNT_INFO.getValue(), "微信公众号");

    private final String value;

    private final String configKey;

    private final String description;

    WxMiniAppTypeEnum(String value, String configKey, String description) {
        this.value = value;
        this.configKey = configKey;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (WxMiniAppTypeEnum item : WxMiniAppTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if (!flag) {
            throw new MyException("不支持的微信小程序类型：{}", value);
        }
    }
}
