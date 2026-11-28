package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 消息发送范围枚举
 **/
@Getter
public enum MessageRangeTypeEnum {

    APPOINT(-1, "指定用户"),

    ALL(0, "全部用户"),

    SYSTEM(1, "系统用户"),

    PERSON(2, "个人用户"),

    UNIT(3, "单位用户"),

    UNIVERSITY(4, "院校用户");

    private final Integer value;

    private final String description; // 投递状态描述

    MessageRangeTypeEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(Integer value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (MessageRangeTypeEnum item : MessageRangeTypeEnum.values()) {
                if (ObjUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的消息发送范围：{}", value);
        }
    }
}
