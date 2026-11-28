package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 证件类型枚举
 * @author qun
 */
@Getter
public enum CertificateTypeEnum {

    zjlx1("zjlx1", "身份证"),

    zjlx2("YY", "军官证"),

    zjlx3("zjlx3", "其他证件（护照、台胞证等）");

    private final String value;

    private final String description;

    CertificateTypeEnum(String value, String description) {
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
            throw new MyException("不支持的证件类型：{}", value);
        }
    }
}
