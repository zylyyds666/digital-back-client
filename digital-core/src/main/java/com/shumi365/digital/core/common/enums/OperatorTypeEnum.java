package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 运营商类型枚举
 * @author qun
 */
@Getter
public enum OperatorTypeEnum {

    All(0, "三网"),

    CM(1, "移动"),

    CU(2, "联通"),

    CT(3, "电信"),

    ;

    private final Integer value;

    private final String description;

    OperatorTypeEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (OperatorTypeEnum item : OperatorTypeEnum.values()) {
                if (ObjUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的运营商类型：{}", value);
        }
    }
}
