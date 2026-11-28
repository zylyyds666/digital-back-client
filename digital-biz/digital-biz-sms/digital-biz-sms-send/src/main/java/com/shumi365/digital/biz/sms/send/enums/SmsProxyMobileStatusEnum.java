package com.shumi365.digital.biz.sms.send.enums;

import lombok.Getter;

/**
 * 代发手机号-状态枚举
 */
@Getter
public enum SmsProxyMobileStatusEnum {

    VALID("VALID", "有效"),
    INVALID("INVALID", "无效"),
    DUPLICATE("DUPLICATE", "重复");

    private final String value;
    private final String description;

    SmsProxyMobileStatusEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static String getDescriptionByValue(String value) {
        if (value == null) return null;
        for (SmsProxyMobileStatusEnum item : values()) {
            if (item.getValue().equals(value)) {
                return item.getDescription();
            }
        }
        return value;
    }
}
