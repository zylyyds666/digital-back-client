package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 短信消息模板枚举
 * @author qun
 */
@Getter
public enum MessageTemplateSmsEnum {

    /*********系统消息*********/
    sys_notice("sys_notice", "{custom}"),

    sys_captcha("sys_captcha", "您本次操作的验证码为：{code}。请您尽快填写，5分钟内有效，请勿告诉他人。");


    private final String value;

    private final String description;

    MessageTemplateSmsEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (MessageTemplateSmsEnum item : MessageTemplateSmsEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的短信消息模板：{}", value);
        }
    }
}
