package com.shumi365.digital.core.common.enums;

import lombok.Getter;

/**
 * redis缓存key枚举
 * @author qun
 */
@Getter
public enum RedisCacheKeyEnum {

    login_fail_flag("login_fail_flag:", ""),

    login_time_limit("login_time_limit:", ""),

    cookie_visit_name("cookie_visit_name", "每日访问数"),




    area("area:", "地域"),






    ;

    private final String value;

    private final String description;

    RedisCacheKeyEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static String getRedisCacheKey(String value, String target) {
        if (null == value) {
            value = "";
        }
        if (null == target) {
            target = "";
        }

        return value + target;
    }
}
