package com.shumi365.digital.biz.sms.send.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 短信发送类型枚举
 */
@Getter
@AllArgsConstructor
public enum SmsSendTypeEnum {

    NORMAL("NORMAL", "普通发送"),
    VARIABLE("VARIABLE", "变量发送");

    private final String code;
    private final String desc;

    /**
     * 根据code获取描述
     */
    public static String getDescByCode(String code) {
        if (code == null) {
            return null;
        }
        return Arrays.stream(values())
                .filter(e -> e.getCode().equals(code))
                .findFirst()
                .map(SmsSendTypeEnum::getDesc)
                .orElse(null);
    }
}
