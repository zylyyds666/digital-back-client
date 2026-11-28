package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 是否状态枚举
 * @author qun
 */
@Getter
public enum YesOrNoStatusEnum {

    NO(0, "否"),

    YES(1, "是");

    private final Integer value;

    private final String description;

    YesOrNoStatusEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(Integer value) {
        boolean flag = ObjUtil.equals(NO.getValue(), value) || ObjUtil.equals(YES.getValue(), value);
        if(!flag) {
            throw new MyException("不支持的是否状态：{}", value);
        }
    }
}
