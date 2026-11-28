package com.shumi365.digital.core.common.enums;

import lombok.Getter;

/**
 * 登录异常提示语枚举
 **/
@Getter
public enum AuthExceptionEnum {

    VALID_CODE_EMPTY("验证码不能为空"),

    VALID_CODE_REQ_NO_EMPTY("验证码唯一标识不能为空"),

    VALID_CODE_ERROR("验证码错误"),

    ACCOUNT_ERROR("账号错误"),

    ACCOUNT_DISABLED("账号已停用"),

    PWD_ERROR("账号或密码错误"),

    PHONE_FORMAT_ERROR("手机号格式错误"),

    PHONE_ERROR("手机号不存在"),

    USER_TYPE_EMPTY("用户类型不能为空"),

    USER_TYPE_ERROR("用户类型错误"),

    CLIENT_TYPE_EMPTY("客户端类型不能为空"),

    CLIENT_TYPE_ERROR("客户端类型错误"),

    PWD_DECRYPT_ERROR("密码解密失败，请检查前端公钥"),

    PWD_REPEAT("密码和过去5次的密码重复"),

            ;
    private final String value;

    AuthExceptionEnum(String value) {
        this.value = value;
    }
}
