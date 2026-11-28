package com.shumi365.digital.biz.sms.send.enums;

import lombok.Getter;

/**
 * 代发手机号-号码来源枚举
 */
@Getter
public enum SmsProxySourceEnum {

    MANUAL("MANUAL", "手动添加"),
    CONTACT_BOOK("CONTACT_BOOK", "通讯录"),
    FILE_IMPORT("FILE_IMPORT", "导入"),
    VARIABLE_FILE("VARIABLE_FILE", "变量导入");

    private final String value;
    private final String description;

    SmsProxySourceEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static String getDescriptionByValue(String value) {
        if (value == null) return null;
        for (SmsProxySourceEnum item : values()) {
            if (item.getValue().equals(value)) {
                return item.getDescription();
            }
        }
        return value;
    }
}
