package com.shumi365.digital.core.common.utils;

import lombok.extern.slf4j.Slf4j;

/**
 * 数字工具类
 * @author qun
 * @since 2026/01/05
 */
@Slf4j
public class NumberUtil {

    /**
     * 判断字符串是否为数字
     * 单纯的判断每个字符，判断是否是数字，如果有一个字符不是数字，则返回false
     * 示例：
     * "" 是不是数字：false
     * " " 是不是数字：false
     * null 是不是数字：false
     * 1,200 是不是数字：false
     * 1 是不是数字：true
     * -1 是不是数字：false
     * 200 是不是数字：true
     * 3000.00 是不是数字：false
     * 0b11001 是不是数字：false
     * 012 是不是数字：true
     * 0x12 是不是数字：false
     * 0xAF 是不是数字：false
     * 12.12d 是不是数字：false
     * 12E4 是不是数字：false
     * 12.123f 是不是数字：false
     * 1_000_000 是不是数字：false
     * @param str 待判断的字符串
     * @return 结果
     */
    public static boolean isNumeric(String str) {
        if (null == str || str.isEmpty()) {
            return false;
        }
        return str.matches("\\d+");
    }


    public static void main(String[] args) {
        // false
        System.out.println("\"\" 是不是数字："+isNumeric(""));
        // false
        System.out.println("\" \" 是不是数字："+isNumeric(" "));
        // false
        System.out.println("null 是不是数字："+isNumeric(null));
        // false
        System.out.println("1,200 是不是数字："+isNumeric("1,200"));
        // true
        System.out.println("1 是不是数字："+isNumeric("1"));
        // false
        System.out.println("-1 是不是数字："+isNumeric("-1"));
        // true
        System.out.println("200 是不是数字："+isNumeric("200"));
        // false
        System.out.println("3000.00 是不是数字："+isNumeric("3000.00"));
        // false
        System.out.println("0b11001 是不是数字："+isNumeric("0b11001"));
        // true
        System.out.println("012 是不是数字："+isNumeric("012"));
        // false
        System.out.println("0x12 是不是数字："+isNumeric("0x12"));
        // false
        System.out.println("0xAF 是不是数字："+isNumeric("0xAF"));
        // false
        System.out.println("12.12d 是不是数字："+isNumeric("12.12d"));
        // false
        System.out.println("12E4 是不是数字："+isNumeric("12E4"));
        // false
        System.out.println("12.123f 是不是数字："+isNumeric("12.123f"));
        // false
        System.out.println("1_000_000 是不是数字："+isNumeric("1_000_000"));
        // true
        System.out.println("10691234 是不是数字："+isNumeric("10691234"));
    }
}
