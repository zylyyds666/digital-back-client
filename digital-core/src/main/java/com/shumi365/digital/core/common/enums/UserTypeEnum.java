package com.shumi365.digital.core.common.enums;

import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 用户类型枚举
 * @author qun
 */
@Getter
public enum UserTypeEnum {

    SYSTEM(1, "系统用户"),

    UNIT(2, "企业用户"),

    AGENT(3, "代理商用户");

    private final Integer value;

    private final String description;

    UserTypeEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(Integer value) {
        boolean flag = SYSTEM.getValue() == value || UNIT.getValue() == value || AGENT.getValue() == value;
        if(!flag) {
            throw new MyException("不支持的用户类型：{}", value);
        }
    }

    public static void validateNotSystem(Integer value) {
        boolean flag = UNIT.getValue() == value || AGENT.getValue() == value;
        if(!flag) {
            throw new MyException("不支持的用户类型：{}", value);
        }
    }

    public static void validateSystem(Integer value) {
        boolean flag = SYSTEM.getValue() == value;
        if(!flag) {
            throw new MyException("不支持的用户类型：{}", value);
        }
    }
}
