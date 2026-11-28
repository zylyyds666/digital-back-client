package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 微信公众号消息模板枚举
 *
 * @author qun
 */
@Getter
public enum MessageTemplateWechatEnum {

    /*********系统消息*********/
    sys_notice("sys_notice", "{custom}", "");


    private final String value;

    private final String description;

    private final String templateId;

    MessageTemplateWechatEnum(String value, String description, String templateId) {
        this.value = value;
        this.description = description;
        this.templateId = templateId;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (MessageTemplateWechatEnum item : MessageTemplateWechatEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if (!flag) {
            throw new MyException("不支持的微信公众号消息模板：{}", value);
        }
    }
}
