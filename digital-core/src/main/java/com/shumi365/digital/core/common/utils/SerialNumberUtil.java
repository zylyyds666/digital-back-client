package com.shumi365.digital.core.common.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 编号生成工具类
 */
public class SerialNumberUtil {
//    private static final String PREFIX = "XM";
    private static final int RANDOM_DIGITS_LENGTH = 4;

    /**
     * 生成项目编号
     * @return 项目编号字符串
     */
    public static String generateProjectNumber(String data) {
        // 获取当前日期并格式化为年月日
        LocalDate now = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String datePart = now.format(formatter);

        // 生成4位随机数字
        String randomPart = String.format("%0" + RANDOM_DIGITS_LENGTH + "d", ThreadLocalRandom.current().nextInt((int) Math.pow(10, RANDOM_DIGITS_LENGTH)));

        // 组合前缀、日期和随机数
        return data + datePart + randomPart;
    }

}
