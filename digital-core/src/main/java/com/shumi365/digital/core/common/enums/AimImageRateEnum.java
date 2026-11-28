package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * aim短信素材图片比例
 */
@Getter
public enum AimImageRateEnum {
    oneToOne("oneToOne", "1:1比例"),

    sixteenToNine("sixteenToNine", "指16:9比例"),

    threeToOne("threeToOne", "3:1比例"),

    fortyEightToSixtyFive("fortyEightToSixtyFive", "48:65比例");

    private final String value;

    private final String description;

    AimImageRateEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }
    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (AimImageRateEnum item : AimImageRateEnum.values()) {
                if (ObjUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if (!flag) {
            throw new MyException("不支持的素材图片比例：{}", value);
        }
    }
}
