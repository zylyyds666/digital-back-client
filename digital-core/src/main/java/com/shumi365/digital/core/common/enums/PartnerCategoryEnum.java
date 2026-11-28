package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 合作伙伴分类枚举
 * @author qun
 */
@Getter
public enum PartnerCategoryEnum {

    custom("customer", "客户"),

    supplier("supplier", "供应商"),

    ;

    private final String value;

    private final String description;

    PartnerCategoryEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (PartnerCategoryEnum item : PartnerCategoryEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("合作伙伴分类：{}", value);
        }
    }
}
