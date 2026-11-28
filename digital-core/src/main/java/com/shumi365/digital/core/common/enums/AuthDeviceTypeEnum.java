package com.shumi365.digital.core.common.enums;

import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 设备类型枚举
 **/
@Getter
public enum AuthDeviceTypeEnum {

    /**
     * PC端
     */
    PC("PC", "PC端"),

    /**
     * 小程序端
     */
    MINI("MINI", "微信小程序端");

    private final String value;

    private final String description; // 投递状态描述

    AuthDeviceTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = PC.getValue().equals(value) || MINI.getValue().equals(value);
        if(!flag) {
            throw new MyException("不支持的设备类型：{}", value);
        }
    }
}
