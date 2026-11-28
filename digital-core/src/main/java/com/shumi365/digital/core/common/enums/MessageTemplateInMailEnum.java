package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 站内信消息模板枚举
 * @author qun
 */
@Getter
public enum MessageTemplateInMailEnum {

    /*********系统消息*********/
    sys_notice("sys_notice", "{custom}");

    private final String value;

    private final String description;

    MessageTemplateInMailEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (MessageTemplateInMailEnum item : MessageTemplateInMailEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的站内信消息模板：{}", value);
        }
    }
}
