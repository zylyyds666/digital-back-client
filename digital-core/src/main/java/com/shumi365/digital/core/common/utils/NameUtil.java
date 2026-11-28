package com.shumi365.digital.core.common.utils;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 用户名验证工具类
 * @author qun
 */
@Slf4j
public class NameUtil {

    public static final String regUsername = "^[a-zA-Z][a-zA-Z0-9_]{3,19}$";

    public static final String regPassword = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[~!@#$%^&*()_+=?/,.])[A-Za-z\\d~!@#$%^&*()_+=?/,.]{8,20}$";

    public static final String regMobile = "^[1][3-9][0-9]{9}$";

    public static final String regEmail = "^(([^<>()\\[\\]\\\\.,;:\\s@\"]+(\\.[^<>()\\[\\]\\\\.,;:\\s@\"]+)*)|(\".+\"))@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$";

    /**
     * 字母开头，由字母、数字、下划线组成，长度在4-20位之间
     */
    private static final Pattern pUsername = Pattern.compile(regUsername);

    /**
     * 由大小写字母、数字、特殊字符组成，长度在8-20位之间
     */
    private static final Pattern pPassword = Pattern.compile(regPassword);

    /**
     * 普通用户11位手机号
     * 10、11、12开头的号码已分配给特定机构
     */
    private static final Pattern pMobile = Pattern.compile(regMobile);

    /**
     * 邮箱
     * <a href="http://emailregex.com/">...</a>
     */
    private static final Pattern pEmail = Pattern.compile(regEmail);

    public static boolean username(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = pUsername.matcher(v);
        return m.matches();
    }

    public static boolean password(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = pPassword.matcher(v);
        return m.matches();
    }

    public static boolean mobile(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = pMobile.matcher(v);
        return m.matches();
    }

    public static boolean email(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = pEmail.matcher(v);
        return m.matches();
    }
}
