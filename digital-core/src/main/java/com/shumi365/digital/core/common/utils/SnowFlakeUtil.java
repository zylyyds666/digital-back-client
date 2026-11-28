package com.shumi365.digital.core.common.utils;

import cn.hutool.core.util.IdUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author qun
 */
@Slf4j
public class SnowFlakeUtil {

    public static void main(String[] args) {
    }

    public static Long nextId() {
        return IdUtil.getSnowflakeNextId();
    }

    public static String nextIdStr() {
        return IdUtil.getSnowflakeNextIdStr();
    }
}
