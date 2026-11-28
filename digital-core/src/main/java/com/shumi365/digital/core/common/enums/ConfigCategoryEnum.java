package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 配置分类枚举
 *
 * @author qun
 */
@Getter
public enum ConfigCategoryEnum {

    SYS_WEBSITE("SYS_WEBSITE", "网站配置"),

    SYS_PRIVACY_AGREEMENT("SYS_PRIVACY_AGREEMENT", "隐私协议"),

    SYS_USER_AGREEMENT("SYS_USER_AGREEMENT", "用户协议"),

    SYS_ABOUT_US("SYS_ABOUT_US", "关于我们"),

    SMS_USED("SMS_USED", "短信配置"),

    SMS_SHUMI("SMS_SHUMI", "数米短信配置"),

    OSS_USED("OSS_USED", "OSS配置"),

    OSS_TENCENT("OSS_TENCENT", "腾讯云COS存储配置"),

    WECHAT_OFFICIAL_ACCOUNT("WECHAT_OFFICIAL_ACCOUNT", "微信公众号配置"),

    WECHAT_MINI_PROGRAM_PERSON("WECHAT_MINI_PROGRAM_PERSON", "个人微信小程序配置"),

    WECHAT_MINI_PROGRAM_UNIT("WECHAT_MINI_PROGRAM_UNIT", "单位微信小程序配置"),

    WECHAT_MINI_PROGRAM_UNIVERSITY("WECHAT_MINI_PROGRAM_UNIVERSITY", "院校微信小程序配置"),

    WECHAT_OFFICIAL_ACCOUNT_INFO("WECHAT_OFFICIAL_ACCOUNT_INFO", "微信公众号配置基本信息"),

    SECURITY_CONFIGURATION("SECURITY_CONFIGURATION", "安全配置");

    private final String value;

    private final String description;

    ConfigCategoryEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (ConfigCategoryEnum item : ConfigCategoryEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if (!flag) {
            throw new MyException("不支持的配置分类：{}", value);
        }
    }
}
