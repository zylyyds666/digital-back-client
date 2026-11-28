package com.shumi365.digital.biz.sms.send.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 明细发送状态枚举
 */
@Getter
@AllArgsConstructor
public enum SmsItemSendStatusEnum {

    PENDING("PENDING", "待发送"),
    SENDING("SENDING", "发送中"),
    SUCCESS("SUCCESS", "成功"),
    FAIL("FAIL", "失败"),
    SKIP("SKIP", "跳过");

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
                .map(SmsItemSendStatusEnum::getDesc)
                .orElse(null);
    }
}
