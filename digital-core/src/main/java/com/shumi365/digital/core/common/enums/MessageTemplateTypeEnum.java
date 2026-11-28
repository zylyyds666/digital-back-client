package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 消息模板类型枚举
 * @author qun
 */
@Getter
public enum MessageTemplateTypeEnum {

    /*********系统消息*********/
    sys_notice("sys_notice", MessageTypeEnum.NOTICE.getValue(), true, false, false, "系统通知"),

    sys_captcha("sys_captcha", MessageTypeEnum.NOTICE.getValue(), false, false, true, "短信验证码"),


    /*********单位业务消息*********/
    unit_audit_pass("unit_audit_pass", MessageTypeEnum.BUSINESS.getValue(), true, true, true, "资质审核"),

    unit_audit_refuse("unit_audit_refuse", MessageTypeEnum.BUSINESS.getValue(), true, true, true, "资质审核");


    private final String value;

    private final String messageType;

    private final boolean sendInMail; // 站内信

    private final boolean sendWeChat; // 微信公众号

    private final boolean sendSms; // 短信

    private final String description;

    MessageTemplateTypeEnum(String value, String messageType, boolean sendInMail, boolean sendWeChat, boolean sendSms, String description) {
        this.value = value;
        this.messageType = messageType;
        this.sendInMail = sendInMail;
        this.sendWeChat = sendWeChat;
        this.sendSms = sendSms;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (MessageTemplateTypeEnum item : MessageTemplateTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的消息模板类型：{}", value);
        }
    }
}
