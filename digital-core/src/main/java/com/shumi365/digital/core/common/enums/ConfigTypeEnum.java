package com.shumi365.digital.core.common.enums;

import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 系统参数类型枚举
 * @author qun
 */
@Getter
public enum ConfigTypeEnum {

    INNER("Y", "系统内置"),

    OUTER("N", "业务参数");

    private final String value;

    private final String description;

    ConfigTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = INNER.getValue().equals(value) || OUTER.getValue().equals(value);
        if(!flag) {
            throw new MyException("不支持的参数类型：{}", value);
        }
    }
}
