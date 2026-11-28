package com.shumi365.digital.auth.common.aop;

import com.shumi365.digital.auth.utils.LogUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.utils.JacksonUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.NamedThreadLocal;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Date;

/**
 * Spring AOP实现日志管理
 */
@Aspect
@Component
@Slf4j
public class OperateLogAspect {
    private static final ThreadLocal<Date> THREAD_LOCAL_BEGIN_TIME = new NamedThreadLocal<>("ThreadLocal beginTime");

    /**
     * 排除敏感属性字段
     */
    public static final String[] EXCLUDE_PROPERTIES = { "password", "oldPassword", "newPassword", "confirmPassword" };

    /**
     * Controller层切点,注解方式
     */
    @Pointcut("@annotation(com.shumi365.digital.core.common.annotation.OperateLog)")
    public void controllerAspect() {

    }

    /**
     * 前置通知 (在方法执行之前返回)用于拦截Controller层记录用户的操作的开始时间
     * @param joinPoint 切点
     */
    @Before("controllerAspect()")
    public void doBefore(JoinPoint joinPoint) {

        // 线程绑定变量（该数据只有当前请求的线程可见）
        THREAD_LOCAL_BEGIN_TIME.set(new Date());
    }

    /**
     * 后置通知(在方法执行之后并返回数据) 用于拦截Controller层无异常的操作
     * @param joinPoint 切点
     */
    @AfterReturning(value = "controllerAspect()", returning = "jsonResult")
    public void doAfterReturning(JoinPoint joinPoint, Object jsonResult) {
        try {
            MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
            Method method = methodSignature.getMethod();
            OperateLog operateLog = method.getAnnotation(OperateLog.class);

            // 请求开始时间
            long beginTime = THREAD_LOCAL_BEGIN_TIME.get().getTime();
            long endTime = System.currentTimeMillis();
            // 请求耗时
            long logElapsedTime = endTime - beginTime;
            THREAD_LOCAL_BEGIN_TIME.remove();

            LogUtil.executeOperationLog(operateLog, LoginUtil.getLoginUserIdDefaultNull(), joinPoint, JacksonUtil.to(jsonResult), logElapsedTime);
        } catch (Exception e) {
            log.error("AOP后置通知异常", e);
        }
    }


    /**
     * 操作发生异常记录日志
     *
     * @param joinPoint
     * @param exception
     */
    @AfterThrowing(pointcut = "controllerAspect()", throwing = "exception")
    public void doAfterThrowing(JoinPoint joinPoint, Exception exception) {
        try {
            MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
            Method method = methodSignature.getMethod();
            OperateLog operateLog = method.getAnnotation(OperateLog.class);

            // 请求开始时间
            long beginTime = THREAD_LOCAL_BEGIN_TIME.get().getTime();
            long endTime = System.currentTimeMillis();
            // 请求耗时
            long logElapsedTime = endTime - beginTime;
            THREAD_LOCAL_BEGIN_TIME.remove();

            //异步记录日志
            LogUtil.executeExceptionLog(operateLog, LoginUtil.getLoginUserIdDefaultNull(), joinPoint, exception, logElapsedTime);
        } catch (Exception e) {
            log.error("AOP后置通知异常", e);
        }
    }
}
