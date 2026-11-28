package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 消息类型枚举
 **/
@Getter
public enum MessageTypeEnum {

    NOTICE("1", "系统通知"),

    BUSINESS("2", "业务通知");

    private final String value;

    private final String description; // 投递状态描述

    MessageTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (MessageTypeEnum item : MessageTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的消息类型：{}", value);
        }
    }
}
