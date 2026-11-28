package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 审核状态枚举
 *
 * @author qun
 */
@Getter
public enum CheckStatusEnum {

    SUBMIT(0, "未审核"),

    PASS(1, "已审核"),

    REFUSE(2, "已驳回")

    ;

    private final Integer value;

    private final String description;

    CheckStatusEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (CheckStatusEnum item : CheckStatusEnum.values()) {
                if (ObjUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的审核状态：{}", value);
        }
    }
}
