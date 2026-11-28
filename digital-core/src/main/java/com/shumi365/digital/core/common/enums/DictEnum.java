package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 字典类型枚举
 *
 * @author qun
 */
@Getter
public enum DictEnum {

    business_type("business_type", "业务类型"),

    document_type("document_type", "企业证件类型"),

    corporateId_card_type("corporateId_card_type", "法人证件类型"),

    nationality("nationality", "国籍");

    private final String value;

    private final String description;

    DictEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (DictEnum item : DictEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if (!flag) {
            throw new MyException("不支持的字典类型：{}", value);
        }
    }
}
