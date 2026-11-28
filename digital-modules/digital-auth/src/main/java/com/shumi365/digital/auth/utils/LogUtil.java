package com.shumi365.digital.auth.utils;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.servlet.ServletUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.shumi365.digital.auth.domain.vo.LoginUser;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.utils.IpRegionUtil;
import com.shumi365.digital.core.common.utils.JacksonUtil;
import com.shumi365.digital.core.common.utils.JoinPointUtil;
import com.shumi365.digital.core.common.utils.ServletUtils;
import com.shumi365.digital.system.domain.entity.SysLogOperate;
import com.shumi365.digital.system.service.ISysLogOperateService;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;

import javax.servlet.http.HttpServletRequest;
import java.util.Base64;
import java.util.Date;

/**
 * 日志工具类
 *
 * @date 2023-09-30
 */
@Slf4j
public class LogUtil {

    private static final ISysLogOperateService sysLogOperateService = SpringUtil.getBean(ISysLogOperateService.class);


    /**
     * 记录操作日志
     *
     * @author qun
     * @date 2023-09-30
     */
    public static void executeOperationLog(OperateLog operateLog, Long userId, JoinPoint joinPoint, String jsonResult, long costTime) {
        SysLogOperate logOperate = genBaseOpLog();
        ThreadUtil.execute(() -> {
            try {
                Result<Object> resultObj = JacksonUtil.from(jsonResult, Result.class);
                int resultCode = 1;
                if (null != resultObj) {
                    if (resultObj.isSuccess()) {
                        resultCode = 0;
                    }
                }
                logOperate.setTitle(operateLog.name());
                logOperate.setLogType(operateLog.type().name());
                logOperate.setRequestParam(JoinPointUtil.getArgsJsonString(joinPoint));
                logOperate.setAddress(IpRegionUtil.getBriefLocationByIp(logOperate.getIp()));
                logOperate.setStatus(String.valueOf(resultCode));
                logOperate.setMessage(jsonResult);
                logOperate.setCostTime((int) costTime);

                createLogSignValue(logOperate);

                sysLogOperateService.save(logOperate);
            } catch (Exception e) {
                log.error("添加操作日志异常", e);
            }
        });
    }

    /**
     * 记录异常日志
     *
     * @author qun
     * @date 2023-09-30
     */
    public static void executeExceptionLog(OperateLog operateLog, Long userId, JoinPoint joinPoint, Exception exception, long costTime) {
        SysLogOperate logOperate = genBaseOpLog();
        ThreadUtil.execute(() -> {
            try {
                logOperate.setTitle(operateLog.name());
                logOperate.setLogType(operateLog.type().name());
                logOperate.setRequestParam(JoinPointUtil.getArgsJsonString(joinPoint));
                logOperate.setAddress(IpRegionUtil.getBriefLocationByIp(logOperate.getIp()));
                logOperate.setDevice(StpUtil.getLoginDevice());
                logOperate.setStatus("1");
                logOperate.setMessage(ExceptionUtil.stacktraceToString(exception, Integer.MAX_VALUE));
                logOperate.setCostTime((int) costTime);

                createLogSignValue(logOperate);

                sysLogOperateService.save(logOperate);
            } catch (Exception e) {
                log.error("添加操作日志异常", e);
            }
        });
    }


    /**
     * 构建基础操作日志
     *
     * @author qun
     * @date 2023-09-30
     */
    private static SysLogOperate genBaseOpLog() {
        HttpServletRequest request = ServletUtils.getRequest();
        UserAgent userAgent = UserAgentUtil.parse(request.getHeader("user-agent"));
        String ip = ServletUtil.getClientIP(request);

        SysLogOperate logOperate = new SysLogOperate();
        logOperate.setRequestUri(request.getRequestURI());
        logOperate.setRequestMethod(request.getMethod());
        logOperate.setIp(ip);
        logOperate.setBrowser(userAgent.getBrowser().getName());
        logOperate.setOs(userAgent.getOs().getName());
        logOperate.setUserAgent(JSONUtil.toJsonStr(userAgent));

        Long userId = LoginUtil.getLoginUserIdDefaultNull();
        logOperate.setCreateTime(new Date());
        logOperate.setCreateBy(userId);
        if (null != userId) {
            LoginUser loginUser = LoginUtil.getLoginUser();
            if (null != loginUser) {
                logOperate.setUsername(loginUser.getUsername());
                logOperate.setUserType(loginUser.getUserType());
            }
        }

        return logOperate;
    }

    /**
     * 构建日志完整性保护签名数据
     */
    private static void createLogSignValue(SysLogOperate sysLogOperate) {

    }
}
