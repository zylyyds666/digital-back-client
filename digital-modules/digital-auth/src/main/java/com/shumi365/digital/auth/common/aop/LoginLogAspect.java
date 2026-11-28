package com.shumi365.digital.auth.common.aop;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.extra.servlet.ServletUtil;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.domain.vo.LoginUser;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.core.common.annotation.LoginLog;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.utils.IpRegionUtil;
import com.shumi365.digital.core.common.utils.ServletUtils;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import com.shumi365.digital.core.common.utils.ThreadPoolUtil;
import com.shumi365.digital.system.domain.entity.SysLogLogin;
import com.shumi365.digital.system.service.ISysLogLoginService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.NamedThreadLocal;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Spring AOP实现日志管理
 */
@Aspect
@Component
@Slf4j
public class LoginLogAspect {

    private static final ThreadLocal<Date> THREAD_LOCAL_BEGIN_TIME = new NamedThreadLocal<>("ThreadLocal beginTime");

    @Autowired
    private ISysLogLoginService sysLogLoginService;

    /**
     * Controller层切点,注解方式
     */
    @Pointcut("@annotation(com.shumi365.digital.core.common.annotation.LoginLog)")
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
    @AfterReturning(value = "controllerAspect()", returning = "obj")
    public void after(JoinPoint joinPoint, Object obj) {
        Long startTime = System.currentTimeMillis();
        try {
            Result<Object> resultObj = (Result<Object>)(obj);
            int resultCode = 1;
            String resultMessage = "";
            if (null != resultObj) {
                if (resultObj.isSuccess()) {
                    resultCode = 0;
                }
                resultMessage = resultObj.getMessage();
            }

            String device = "", isMobile = "PC端";

            HttpServletRequest request = ServletUtils.getRequest();
            UserAgent userAgent = UserAgentUtil.parse(request.getHeader("user-agent"));
            if (userAgent != null) {
                if (userAgent.isMobile()) {
                    isMobile = "移动端";
                }
                device = userAgent.getBrowser().toString() + " " + userAgent.getVersion() + " | " + userAgent.getPlatform().toString()
                        + " " + userAgent.getOs().toString() + " | " + isMobile;
            }

            MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
            Method method = methodSignature.getMethod();
            LoginLog loginLog = method.getAnnotation(LoginLog.class);

            Long userId = LoginUtil.getLoginUserIdDefaultNull();
            String ip = ServletUtil.getClientIP(request);
            SysLogLogin logLogin = new SysLogLogin();
            logLogin.setCreateTime(new Date());
            logLogin.setCreateBy(userId);
            logLogin.setTitle(loginLog.name());
            logLogin.setLogType(loginLog.type().name());
            logLogin.setRequestUri(request.getRequestURI());
            logLogin.setRequestMethod(request.getMethod());
            logLogin.setRequestParam(JSONUtil.toJsonStr(request.getParameterMap()));
            logLogin.setIp(ip);
            logLogin.setAddress(IpRegionUtil.getBriefLocationByIp(ip));
            logLogin.setDevice(StpUtil.getLoginDevice());
            logLogin.setBrowser(userAgent.getBrowser().getName());
            logLogin.setOs(userAgent.getOs().getName());
            logLogin.setUserAgent(JSONUtil.toJsonStr(userAgent));
            logLogin.setStatus(String.valueOf(resultCode));
            logLogin.setMessage(resultMessage);
            if (null != userId) {
                LoginUser loginUser = LoginUtil.getLoginUser();
                if (null != loginUser) {
                    logLogin.setUsername(loginUser.getUsername());
                    logLogin.setUserType(loginUser.getUserType());
                }
            }
            // 请求开始时间
            long beginTime = THREAD_LOCAL_BEGIN_TIME.get().getTime();
            long endTime = System.currentTimeMillis();
            // 请求耗时
            Long logElapsedTime = endTime - beginTime;
            logLogin.setCostTime(logElapsedTime.intValue());



            // 调用线程保存日志
            ThreadPoolUtil.getPool().execute(new SaveLoginLogThread(logLogin, sysLogLoginService));

            THREAD_LOCAL_BEGIN_TIME.remove();
        } catch (Exception e) {
            log.error("AOP后置通知异常", e);
        }
    }

    /**
     * 保存日志至数据库
     */
    private static class SaveLoginLogThread implements Runnable {

        private SysLogLogin logLogin;
        private ISysLogLoginService sysLogLoginService;

        public SaveLoginLogThread(SysLogLogin log, ISysLogLoginService sysLogService) {
            this.logLogin = log;
            this.sysLogLoginService = sysLogService;
        }

        @Override
        public void run() {
            String logStr = logLogin.toString().replaceAll(" +","");
            logLogin.setSignData(SmCryptoUtil.doSignature(logStr));

            sysLogLoginService.save(logLogin);
        }
    }

    /**
     * 获取注解中对方法的描述信息 用于Controller层注解
     * @param joinPoint 切点
     * @return 方法描述
     * @throws Exception
     */
    public static Map<String, Object> getControllerMethodInfo(JoinPoint joinPoint) throws ClassNotFoundException {

        Map<String, Object> map = new HashMap<>(16);
        //获取目标类名
        String targetName = joinPoint.getTarget().getClass().getName();
        //获取方法名
        String methodName = joinPoint.getSignature().getName();
        //获取相关参数
        Object[] arguments = joinPoint.getArgs();
        //生成类对象
        Class<?> targetClass = Class.forName(targetName);
        //获取该类中的方法
        Method[] methods = targetClass.getMethods();

        String name = "";
        Integer type = null;

        for (Method method : methods) {
            if (!method.getName().equals(methodName)) {
                continue;
            }
            Class[] clazzs = method.getParameterTypes();
            if (clazzs.length != arguments.length) {
                //比较方法中参数个数与从切点中获取的参数个数是否相同，原因是方法可以重载哦
                continue;
            }
            name = method.getAnnotation(LoginLog.class).name();
            type = method.getAnnotation(LoginLog.class).type().ordinal();
            map.put("name", name);
            map.put("type", type);
        }
        return map;
    }
}
