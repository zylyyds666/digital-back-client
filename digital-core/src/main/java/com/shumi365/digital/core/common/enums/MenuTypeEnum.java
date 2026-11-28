package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 菜单类型枚举
 * @author qun
 */
@Getter
public enum MenuTypeEnum {

    MENU(1, "菜单"),

    BUTTON(2, "按钮"),

    URL(3, "链接");

    private final Integer value;

    private final String description;

    MenuTypeEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(Integer value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (MenuTypeEnum item : MenuTypeEnum.values()) {
                if (ObjUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的菜单类型：{}", value);
        }
    }
}
