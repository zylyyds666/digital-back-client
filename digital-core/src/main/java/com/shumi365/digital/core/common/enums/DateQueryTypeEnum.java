package com.shumi365.digital.core.common.enums;

import cn.hutool.core.date.DateUtil;
import lombok.Getter;

import java.util.Date;

/**
 * 日期查询类型枚举
 * @author qun
 */
@Getter
public enum DateQueryTypeEnum {

    day("day", "7天"),

    month("month1", "1月"),

    year("year", "年"),


    ;

    private final String value;

    private final String description;

    DateQueryTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    /**
     * 根据开始日期和结束日期获取日期查询类型
     *
     * @param startDate
     * @param endDate
     * @return
     */
    public static String getDateQueryTypeEnum(Date startDate, Date endDate) {
        if (null == startDate && null == endDate) {
            return DateQueryTypeEnum.year.getValue();
        }
        if (null == startDate) {
            startDate = new Date();
        }
        if (null == endDate) {
            endDate = new Date();
        }

        long count = DateUtil.betweenMonth(startDate, endDate, false);

        if (count < 1) {
            return DateQueryTypeEnum.day.getValue();
        } else if (count > 12) {
            return DateQueryTypeEnum.year.getValue();
        } else {
            return DateQueryTypeEnum.month.getValue();
        }
    }
}
