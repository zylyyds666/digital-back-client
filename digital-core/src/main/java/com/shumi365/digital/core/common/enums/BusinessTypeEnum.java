package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 业务类型枚举
 */
@Getter
public enum BusinessTypeEnum {

    captcha("captcha", "验证码"),

    industry("industry", "行业"),

    marketing("marketing", "营销"),

    mixed("mixed", "混发");

    private final String value;

    private final String description;

    BusinessTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (CertificateTypeEnum item : CertificateTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的业务类型：{}", value);
        }
    }

}
