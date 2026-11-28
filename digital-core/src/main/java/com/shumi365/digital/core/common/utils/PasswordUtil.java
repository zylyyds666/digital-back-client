package com.shumi365.digital.core.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

/**
 * 密码工具类
 * @author qun
 * @since 2026/01/05
 */
@Slf4j
public class PasswordUtil {

    /**
     * 字符串常量：空字符串 {@code ""}
     */
    public static final String EMPTY = "";

    /**
     * 字符串常量：空格符 {@code " "}
     */
    public static final String SPACE = " ";

    /**
     * 由大写字母、小写字母、数字和特殊字符）组成，长度在8-16位之间
      */
    public static final String regPassword = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[~!@#$%^&*()_+=?/,.])[A-Za-z\\d~!@#$%^&*()_+=?/,.]{8,16}$";

    /**
     * 由大小写字母、数字、特殊字符组成，长度在8-16位之间
     */
    private static final Pattern validPassword = Pattern.compile(regPassword);

    /**
     * 用于随机选的数字(去掉了1,0,i,o几个容易混淆的字符)
     */
    private static final String BASE_NUMBER = "23456789";
    /**
     * 用于随机选的字符(去掉了1,0,i,o几个容易混淆的字符)
     */
    private static final String BASE_CHAR = "abcdefghjklmnpqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ";
    /**
     * 用于随机选的ASCII字符
     */
    private static final String BASE_ASCII = "~!@#$%^&*()_+-={}[]:;<>?,.";
    /**
     * 用于随机选的字符和数字
     */
    private static final String BASE_CHAR_NUMBER = BASE_CHAR + BASE_NUMBER;
    /**
     * 用于随机选的字符和数字和特殊符号
     */
    private static final String BASE_CHAR_NUMBER_ASCII = BASE_CHAR + BASE_NUMBER + BASE_ASCII;

    /**
     * 生成固定位数接口密码
     *
     * @return String 随机密码
     */
    public static String randomPasswordApi(){
        return randomString(BASE_CHAR_NUMBER_ASCII, 16);
    }

    /**
     * 获得一个随机的字符串
     *
     * @param baseString 随机字符选取的样本
     * @param length     字符串的长度
     * @return 随机字符串
     */
    public static String randomString(final String baseString, int length) {
        if (StringUtils.isEmpty(baseString)) {
            return EMPTY;
        }
        if (length < 1) {
            length = 1;
        }

        final StringBuilder sb = new StringBuilder(length);
        final int baseLength = baseString.length();
        for (int i = 0; i < length; i++) {
            final int number = randomInt(baseLength);
            sb.append(baseString.charAt(number));
        }
        return sb.toString();
    }

    /**
     * 获得指定范围内的随机数 [0,limit)
     *
     * @param limitExclude 限制随机数的范围，不包括这个数
     * @return 随机数
     * @see Random#nextInt(int)
     */
    public static int randomInt(final int limitExclude) {
        return getRandom().nextInt(limitExclude);
    }

    /**
     * 获取随机数生成器对象<br>
     * ThreadLocalRandom是JDK 7之后提供并发产生随机数，能够解决多个线程发生的竞争争夺。
     *
     * <p>
     * 注意：此方法返回的{@link ThreadLocalRandom}不可以在多线程环境下共享对象，否则有重复随机数问题。
     * 见：https://www.jianshu.com/p/89dfe990295c
     * </p>
     *
     * @return {@link ThreadLocalRandom}
     * @since 3.1.2
     */
    public static ThreadLocalRandom getRandom() {
        return ThreadLocalRandom.current();
    }

}
