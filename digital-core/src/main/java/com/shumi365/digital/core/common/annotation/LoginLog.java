package com.shumi365.digital.core.common.annotation;

import com.shumi365.digital.core.common.enums.LoginLogTypeEnum;

import java.lang.annotation.*;

/**
 * 系统日志自定义注解
 * @author qun
 */
@Target({ElementType.PARAMETER, ElementType.METHOD})//作用于参数或方法上
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LoginLog {

    /**
     * 日志名称
     */
    String name() default "";

    /**
     * 日志类型
     */
    LoginLogTypeEnum type() default LoginLogTypeEnum.USERNAME;
}
