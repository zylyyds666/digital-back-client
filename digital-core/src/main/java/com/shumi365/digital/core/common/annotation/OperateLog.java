package com.shumi365.digital.core.common.annotation;

import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;

import java.lang.annotation.*;

/**
 * 操作日志自定义注解
 * @author qun
 */
@Target({ElementType.PARAMETER, ElementType.METHOD})//作用于参数或方法上
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface OperateLog {

    /**
     * 日志名称
     */
    String name() default "";

    /**
     * 日志类型
     */
    OperateLogTypeEnum type() default OperateLogTypeEnum.OTHER;
}
