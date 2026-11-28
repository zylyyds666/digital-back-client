package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 消息渠道枚举
 * @author qun
 */
@Getter
public enum MessageChannelEnum {

    inMail("inMail", "站内信"),

    sms("sms", "短信"),

    weChat("weChat", "微信公众号消息");

    private final String value;

    private final String description;

    MessageChannelEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (MessageChannelEnum item : MessageChannelEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的消息渠道：{}", value);
        }
    }
}
