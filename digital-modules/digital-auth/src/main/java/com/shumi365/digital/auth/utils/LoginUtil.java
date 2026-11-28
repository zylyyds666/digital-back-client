package com.shumi365.digital.auth.utils;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.auth.domain.vo.LoginUser;
import com.shumi365.digital.core.common.enums.AuthDeviceTypeEnum;
import com.shumi365.digital.core.common.enums.AuthExceptionEnum;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

/**
 * 登录鉴权工具类
 * @author qun
 */
public class LoginUtil {

    private static final String AUTH_LOGIN_USER_KEY = "loginUser";

    /**
     * 登录
     * @param loginUser
     * @param deviceType
     * @return token
     */
    public static String login(LoginUser loginUser, String deviceType) {
        if (StrUtil.isBlank(deviceType)) {
            deviceType = AuthDeviceTypeEnum.PC.getValue();
        }
        AuthDeviceTypeEnum.validate(deviceType);

        if (null == loginUser) {
            throw new MyException(AuthExceptionEnum.ACCOUNT_ERROR.getValue());
        }

        if (ObjUtil.equal(DisableStatusEnum.DISABLE.getValue(), loginUser.getStatus())) {
            throw new MyException(AuthExceptionEnum.ACCOUNT_DISABLED.getValue());
        }

        StpUtil.login(loginUser.getUserId(), new SaLoginModel()
                .setDevice(deviceType)
                .setIsLastingCookie(true)
                .setTimeout(60 * 60 * 24 * 7)// 有效期7天
                .setActiveTimeout(60 * 60 * 2)); // 最低活跃频率，单位/秒，多长时间无操作则自动下线

        // 缓存用户信息，此处使用TokenSession为了指定时间内无操作则自动下线
        StpUtil.getTokenSession().set(AUTH_LOGIN_USER_KEY, loginUser);

        return StpUtil.getTokenInfo().tokenValue;
    }

    /**
     * 退出登录
     */
    public static void logout() {
        StpUtil.logout();
    }

    /**
     * 是否登录
     * @return
     */
    public static boolean isLogin() {
        return StpUtil.isLogin();
    }

    /**
     * 获取登录用户账号信息
     * @return
     */
    public static LoginUser getLoginUser() {
        Object object = StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);
        if (null == object) {
            return null;
        }
        return (LoginUser)object;
    }

    /**
     * 获取登录用户账号信息
     * @return
     */
    public static Long getLoginUserId() {
        return StpUtil.getLoginIdAsLong();
    }

    /**
     * 获取登录用户账号类型
     * @return
     */
    public static Integer getLoginUserType() {
        LoginUser loginUser = getLoginUser();

        if (null != loginUser) {
            return loginUser.getUserType();
        }

        return null;
    }

    /**
     * 获取登录系统用户账号信息
     * @return
     */
    public static LoginUser getSystemLoginUser() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), loginUser.getUserType())) {
            return loginUser;
        }

        return null;
    }

    /**
     * 获取登录系统用户账号信息
     * @return
     */
    public static Long getSystemLoginUserId() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), loginUser.getUserType())) {
            return loginUser.getUserId();
        }

        return null;
    }

    /**
     * 获取登录单位用户账号信息
     * @return
     */
    public static LoginUser getUnitLoginUser() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.UNIT.getValue(), loginUser.getUserType())) {
            return loginUser;
        }

        return null;
    }

    /**
     * 获取登录单位用户账号信息
     * @return
     */
    public static Long getUnitLoginUserId() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.UNIT.getValue(), loginUser.getUserType())) {
            return loginUser.getUserId();
        }

        return null;
    }

    /**
     * 获取登录单位id
     * @return
     */
    public static Long getUnitLoginUnitId() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.UNIT.getValue(), loginUser.getUserType())) {
            return loginUser.getInstitutionId();
        }

        return null;
    }

    /**
     * 获取登录代理商用户账号信息
     * @return
     */
    public static LoginUser getAgentLoginUser() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.AGENT.getValue(), loginUser.getUserType())) {
            return loginUser;
        }

        return null;
    }

    /**
     * 获取登录代理商用户账号信息
     * @return
     */
    public static Long getAgentLoginUserId() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.AGENT.getValue(), loginUser.getUserType())) {
            return loginUser.getUserId();
        }

        return null;
    }

    /**
     * 获取登录代理商id
     * @return
     */
    public static Long getAgentLoginUniversityId() {
        LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

        if (null != loginUser && ObjUtil.equal(UserTypeEnum.AGENT.getValue(), loginUser.getUserType())) {
            return loginUser.getInstitutionId();
        }

        return null;
    }

    /*******************************以下操作未登录不抛出异常*********************************/
    /**
     * 获取登录用户账号信息
     * @return
     */
    public static Long getLoginUserIdDefaultNull() {
        if (isLogin()) {
            return StpUtil.getLoginIdAsLong();
        }

        return null;
    }

    /**
     * 获取登录用户账号类型
     * @return
     */
    public static Integer getLoginUserTypeDefaultNull() {
        if (isLogin()) {
            return getLoginUser().getUserType();
        }

        return null;
    }

    /**
     * 获取登录系统用户账号信息
     * @return
     */
    public static LoginUser getSystemLoginUserDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), loginUser.getUserType())) {
                return loginUser;
            }
        }

        return null;
    }

    /**
     * 获取登录系统用户账号信息
     * @return
     */
    public static Long getSystemLoginUserIdDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), loginUser.getUserType())) {
                return loginUser.getUserId();
            }
        }

        return null;
    }

    /**
     * 获取登录单位用户账号信息
     * @return
     */
    public static LoginUser getUnitLoginUserDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.UNIT.getValue(), loginUser.getUserType())) {
                return loginUser;
            }
        }

        return null;
    }

    /**
     * 获取登录单位用户账号信息
     * @return
     */
    public static Long getUnitLoginUserIdDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.UNIT.getValue(), loginUser.getUserType())) {
                return loginUser.getUserId();
            }
        }

        return null;
    }

    /**
     * 获取登录单位id
     * @return
     */
    public static Long getUnitLoginUnitIdDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.UNIT.getValue(), loginUser.getUserType())) {
                return loginUser.getInstitutionId();
            }
        }

        return null;
    }

    /**
     * 获取登录代理商用户账号信息
     * @return
     */
    public static LoginUser getAgentLoginUserDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.AGENT.getValue(), loginUser.getUserType())) {
                return loginUser;
            }
        }


        return null;
    }

    /**
     * 获取登录代理商用户账号信息
     * @return
     */
    public static Long getAgentLoginUserIdDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.AGENT.getValue(), loginUser.getUserType())) {
                return loginUser.getUserId();
            }
        }


        return null;
    }

    /**
     * 获取登录代理商id
     * @return
     */
    public static Long getAgentLoginUniversityIdDefaultNull() {
        if (isLogin()) {
            LoginUser loginUser = (LoginUser) StpUtil.getTokenSession().get(AUTH_LOGIN_USER_KEY);

            if (null != loginUser && ObjUtil.equal(UserTypeEnum.AGENT.getValue(), loginUser.getUserType())) {
                return loginUser.getInstitutionId();
            }
        }

        return null;
    }
}
