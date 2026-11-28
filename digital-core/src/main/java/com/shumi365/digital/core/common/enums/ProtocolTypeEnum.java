package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 协议类型枚举
 * @author qun
 * @since 2026-01-05
 */
@Getter
public enum ProtocolTypeEnum {

    http("http", "http"),

    cmpp20("cmpp2.0", "cmpp2.0"),

    cmpp30("cmpp3.0", "cmpp3.0"),

    sgip("sgip", "sgip"),

    smgp("smgp", "smgp"),

    ;

    private final String value;

    private final String description;

    ProtocolTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (ProtocolTypeEnum item : ProtocolTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的协议类型：{}", value);
        }
    }
}
