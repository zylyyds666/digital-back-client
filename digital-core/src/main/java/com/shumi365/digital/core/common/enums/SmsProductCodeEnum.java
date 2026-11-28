package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 短信产品类型枚举
 * @author qun
 */
@Getter
public enum SmsProductCodeEnum {

    textSms("textSms", "文本短信"),

    videoSms("videoSms", "视频短信"),

    voiceSms("voiceSms", "语音短信"),

    flashSms("flashSms", "闪信"),

    intSms("intSms", "国际短信"),

    aim("aim", "AIM短信"),

    ;

    private final String value;

    private final String description;

    SmsProductCodeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (SmsProductCodeEnum item : SmsProductCodeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的短信产品类型：{}", value);
        }
    }
}
