package com.shumi365.digital.core.common.utils;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.extern.slf4j.Slf4j;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 验证工具类
 * @author qun
 */
@Slf4j
public class ValidateUtil {

    public static final String regUsername = "^[a-zA-Z][a-zA-Z0-9_]{3,19}$";

    //  由大写字母、小写字母、数字和其他任意字符（可包含特殊字符）组成，长度在8-16位之间
//    public static final String regPassword = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,16}$";

    public static final String regPassword = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[~!@#$%^&*()_+=?/,.])[A-Za-z\\d~!@#$%^&*()_+=?/,.]{8,20}$";

    public static final String regMobile = "^[1][3-9][0-9]{9}$";

    public static final String regEmail = "^(([^<>()\\[\\]\\\\.,;:\\s@\"]+(\\.[^<>()\\[\\]\\\\.,;:\\s@\"]+)*)|(\".+\"))@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$";

    /**
     * 由字母开头，由字母、数字、下划线组成，长度在4-20位之间
     */
    private static final Pattern validUsername = Pattern.compile(regUsername);

    /**
     * 由大小写字母、数字、特殊字符组成，长度在8-20位之间
     */
    private static final Pattern validPassword = Pattern.compile(regPassword);

    /**
     * 普通用户11位手机号
     * 10、11、12开头的号码已分配给特定机构
     */
    private static final Pattern validMobile = Pattern.compile(regMobile);

    /**
     * 邮箱
     * http://emailregex.com/
     */
    private static final Pattern validEmail = Pattern.compile(regEmail);

    public static void main(String[] args) {
        String username = "asff";
        System.out.println("username：" + username.length() + " " + isUsername(username));

        String password = "2A3a1231,";
        System.out.println("password：" + password.length() + " " + isPassword(password));

//        IdcardUtil
        int size = 100;
        Long startTime = System.currentTimeMillis();
        for (int i=0; i<size; i++) {
            System.out.println("username：" + randomUsername());
        }
        System.out.println("生成100个用户名耗时：" + (System.currentTimeMillis() - startTime));

        for (int i=0; i<size; i++) {
            System.out.println("password：" + randomPassword());
        }

        System.out.println("生成100个密码耗时：" + (System.currentTimeMillis() - startTime));
    }

    /**
     * 随机生成用户名
     * @return
     */
    public static String randomUsername() {
        String str = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String allStr = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_";

        int lengthStr = str.length();
        int lengthAllStr = allStr.length();

        int length = 10;
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<length; i++) {
            if (i == 0) {
                sb.append(str.charAt(RandomUtil.randomInt(lengthStr)));
            } else {
                sb.append(allStr.charAt(RandomUtil.randomInt(lengthAllStr)));
            }
        }

        if (isUsername(sb.toString())) {
            return "_" + sb.toString();
        } else {
            return "_" + randomUsername();
        }
    }

    /**
     * 随机生成密码
     * @return
     */
    public static String randomPassword() {
        String allStr = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789~!@#$%^&*()_+=?/,.";
        int lengthAllStr = allStr.length();

        StringBuilder sb = new StringBuilder();
        int length = 8;
        for (int i=0; i<length; i++) {
            sb.append(allStr.charAt(RandomUtil.randomInt(lengthAllStr)));
        }

        if (isPassword(sb.toString())) {
            return sb.toString();
        } else {
            return randomPassword();
        }
    }

    public static boolean isUsername(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = validUsername.matcher(v);
        if (m.matches()) {
            return true;
        }
        return false;
    }

    public static boolean isPassword(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = validPassword.matcher(v);
        if (m.matches()) {
            return true;
        }
        return false;
    }

    public static void checkUsername(String v) {

        if (StrUtil.isNotBlank(v)) {
            Matcher m = validUsername.matcher(v);
            if (m.matches()) {
                return ;
            }
        }

        throw new MyException("用户名格式不正确");
    }

    public static void checkPassword(String v) {

        if (StrUtil.isNotBlank(v)) {
            Matcher m = validPassword.matcher(v);
            if (m.matches()) {
                return ;
            }
        }

        throw new MyException("密码格式不正确");
    }

    public static boolean isMobile(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = validMobile.matcher(v);
        if (m.matches()) {
            return true;
        }
        return false;
    }

    public static boolean isEmail(String v) {

        if (StrUtil.isBlank(v)) {
            return false;
        }
        Matcher m = validEmail.matcher(v);
        if (m.matches()) {
            return true;
        }
        return false;
    }
}
