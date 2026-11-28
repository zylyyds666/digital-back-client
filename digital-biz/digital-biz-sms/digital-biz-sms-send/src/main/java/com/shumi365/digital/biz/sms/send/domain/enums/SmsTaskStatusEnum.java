package com.shumi365.digital.biz.sms.send.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 任务状态枚举（统一状态，含原调度状态）
 */
@Getter
@AllArgsConstructor
public enum SmsTaskStatusEnum {

    PENDING("PENDING", "待发送"),
    SENDING("SENDING", "发送中"),
    COMPLETED("COMPLETED", "已完成"),
    CANCELED("CANCELED", "已取消");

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
                .map(SmsTaskStatusEnum::getDesc)
                .orElse(null);
    }
}
