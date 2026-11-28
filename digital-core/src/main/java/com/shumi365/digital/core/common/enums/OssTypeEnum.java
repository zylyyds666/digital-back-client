package com.shumi365.digital.core.common.enums;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

/**
 * OSS存储类型枚举
 * @author qun
 */
@Getter
public enum OssTypeEnum {

    OSS_LOCAL("OSS_LOCAL", "LOCAL", "本地存储"),

    OSS_QINIU("OSS_QINIU", "QINIU", "七牛云OSS存储"),

    OSS_ALI("OSS_ALI", "ALI", "阿里云OSS存储"),

    OSS_TENCENT("OSS_TENCENT", "TENCENT", "腾讯云COS存储"),

    OSS_MINIO("OSS_MINIO", "MINIO", "MINIO存储");

    private final String value;

    private final String type;

    private final String description;

    OssTypeEnum(String value, String type, String description) {
        this.value = value;
        this.type = type;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (OssTypeEnum item : OssTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的存储类型：{}", value);
        }
    }
}
