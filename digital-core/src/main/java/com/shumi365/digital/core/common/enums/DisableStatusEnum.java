package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 禁用状态枚举
 * @author qun
 */
@Getter
public enum DisableStatusEnum {

    NORMAL(0, "正常"),

    DISABLE(1, "禁用");

    private final Integer value;

    private final String description;

    DisableStatusEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(Integer value) {
        boolean flag = ObjUtil.equals(NORMAL.getValue(), value) || ObjUtil.equals(DISABLE.getValue(), value);
        if(!flag) {
            throw new MyException("不支持的状态：{}", value);
        }
    }
}
