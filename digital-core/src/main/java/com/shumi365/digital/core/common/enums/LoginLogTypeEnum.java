package com.shumi365.digital.core.common.enums;

import lombok.Getter;

/**
 * 登录日志类型枚举
 * @author qun
 */
@Getter
public enum LoginLogTypeEnum {

    GET_CAPTCHA_SMS("手机验证码"),

    PHONE_REGISTER("手机注册"),

    USERNAME("账号登录"),

    SMS("短信登录"),

    MINI("小程序登录"),

    LOGOUT("退出登录"),

    RETRIEVE_PASSWORD("找回密码"),

    UPDATE_PASSWORD("修改密码"),

    UPDATE_MOBILE("修改手机号");

    private final String value;

    LoginLogTypeEnum(String value) {
        this.value = value;
    }
}
