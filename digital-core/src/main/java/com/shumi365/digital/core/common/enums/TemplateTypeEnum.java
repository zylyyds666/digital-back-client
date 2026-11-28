package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * 模板类型枚举
 * @author qun
 */
@Getter
public enum TemplateTypeEnum {

    RESUME_WORD("RESUME_WORD", "resume.ftl", "简历WORD"),

    RESUME_PDF("RESUME_PDF", "resumeHtml.ftl", "简历PDF");

    private final String value;

    private final String template;

    private final String description;

    TemplateTypeEnum(String value, String template, String description) {
        this.value = value;
        this.template = template;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (ObjUtil.isNotNull(value)) {
            for (TemplateTypeEnum item : TemplateTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的模板类型：{}", value);
        }
    }
}
