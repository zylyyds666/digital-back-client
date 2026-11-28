package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 学历类型枚举
 * @author qun
 */
@Getter
public enum EducationTypeEnum {

    BS("1", "博士"),

    SS("2", "硕士"),

    BK("4", "本科"),

    GZ("6", "高职(专科)"),

    ZK("8", "专科");

    private final String value;

    private final String description;

    EducationTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (EducationTypeEnum item : EducationTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的学历类型：{}", value);
        }
    }
}
