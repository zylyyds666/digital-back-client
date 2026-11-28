package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 导入导出状态枚举
 */
@Getter
public enum ImportExportEnum {

    /**
     * 进行中
     */
    RUNNING("0", "进行中"),

    /**
     * 成功
     */
    SUCCESS("1", "成功"),

    /**
     * 失败
     */
    FAIL("2", "失败");


    private final String value;

    private final String description;

    ImportExportEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (ImportExportEnum item : ImportExportEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if (!flag) {
            throw new MyException("不支持的导入导出状态类型：{}", value);
        }
    }

}
