package com.shumi365.digital.core.common.enums;

import lombok.Getter;

/**
 * 地域编码枚举
 * @author qun
 */
@Getter
public enum AreaCodeEnum {

    CHINA("86", "中国"),

    SHANGHAI("310000", "上海全市"),

    SHANGHAI_CITY("310100", "上海市市辖区"),

    OTHER_AREA("999999", "其他省份");

    private final String value;

    private final String description;

    AreaCodeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }
}
