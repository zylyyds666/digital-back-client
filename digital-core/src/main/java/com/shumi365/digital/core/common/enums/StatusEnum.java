package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 状态枚举
 * @author qun
 */
@Getter
public enum StatusEnum {

    NOTSTART(0, "未开始"),

    RUN(1, "进行中"),

    END(2, "已结束");

    private final Integer value;

    private final String description;

    StatusEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(Integer value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (StatusEnum item : StatusEnum.values()) {
                if (ObjUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的活动状态：{}", value);
        }
    }
}
