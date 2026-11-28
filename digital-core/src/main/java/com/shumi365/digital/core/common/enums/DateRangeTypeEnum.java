package com.shumi365.digital.core.common.enums;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.domain.vo.DateRangeVo;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.Getter;

import java.util.Date;

/**
 * 日期范围类型枚举
 * @author qun
 */
@Getter
public enum DateRangeTypeEnum {

    custom("custom", "自定义"),

    day7("day7", "7天"),

    day15("day15", "15天"),

    month1("month1", "1月"),

    month3("month3", "3月"),

    month6("month6", "6月"),

    month12("month12", "12月");

    private final String value;

    private final String description;

    DateRangeTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public static void validate(String value) {
        boolean flag = false;

        if (StrUtil.isNotBlank(value)) {
            for (DateRangeTypeEnum item : DateRangeTypeEnum.values()) {
                if (StrUtil.equals(item.getValue(), value)) {
                    flag = true;
                    break;
                }
            }
        }

        if(!flag) {
            throw new MyException("不支持的日期范围类型类型：{}", value);
        }
    }

    /**
     * 获取开始日期和结束日期
     * @param value
     * @return
     */
    public static DateRangeVo getDateRangeByValue(String value) {
        DateRangeVo dateRangeVo = new DateRangeVo();
        Date nowDate = new Date();
        if (StrUtil.equals(DateRangeTypeEnum.custom.getValue(), value)) {
            return null;
        } else if (StrUtil.equals(DateRangeTypeEnum.day7.getValue(), value)) {
            dateRangeVo.setEndDate(nowDate);
            dateRangeVo.setStartDate(DateUtil.offsetDay(dateRangeVo.getEndDate(), -7));

            dateRangeVo.setEndDateCompare(DateUtil.offsetDay(dateRangeVo.getStartDate(), -1));
            dateRangeVo.setStartDateCompare(DateUtil.offsetDay(dateRangeVo.getEndDateCompare(), -7));
        } else if (StrUtil.equals(DateRangeTypeEnum.day15.getValue(), value)) {
            dateRangeVo.setEndDate(nowDate);
            dateRangeVo.setStartDate(DateUtil.offsetDay(dateRangeVo.getEndDate(), -15));

            dateRangeVo.setEndDateCompare(DateUtil.offsetDay(dateRangeVo.getStartDate(), -1));
            dateRangeVo.setStartDateCompare(DateUtil.offsetDay(dateRangeVo.getEndDateCompare(), -15));
        } else if (StrUtil.equals(DateRangeTypeEnum.month1.getValue(), value)) {
            dateRangeVo.setEndDate(nowDate);
            dateRangeVo.setStartDate(DateUtil.offsetMonth(dateRangeVo.getEndDate(), -1));

            dateRangeVo.setEndDateCompare(DateUtil.offsetDay(dateRangeVo.getStartDate(), -1));
            dateRangeVo.setStartDateCompare(DateUtil.offsetMonth(dateRangeVo.getEndDateCompare(), -1));
        } else if (StrUtil.equals(DateRangeTypeEnum.month3.getValue(), value)) {
            dateRangeVo.setEndDate(nowDate);
            dateRangeVo.setStartDate(DateUtil.offsetMonth(dateRangeVo.getEndDate(), -3));

            dateRangeVo.setEndDateCompare(DateUtil.offsetDay(dateRangeVo.getStartDate(), -1));
            dateRangeVo.setStartDateCompare(DateUtil.offsetMonth(dateRangeVo.getEndDateCompare(), -3));
        } else if (StrUtil.equals(DateRangeTypeEnum.month6.getValue(), value)) {
            dateRangeVo.setEndDate(nowDate);
            dateRangeVo.setStartDate(DateUtil.offsetMonth(dateRangeVo.getEndDate(), -6));

            dateRangeVo.setEndDateCompare(DateUtil.offsetDay(dateRangeVo.getStartDate(), -1));
            dateRangeVo.setStartDateCompare(DateUtil.offsetMonth(dateRangeVo.getEndDateCompare(), -6));
        } else if (StrUtil.equals(DateRangeTypeEnum.month12.getValue(), value)) {
            dateRangeVo.setEndDate(nowDate);
            dateRangeVo.setStartDate(DateUtil.offsetMonth(dateRangeVo.getEndDate(), -12));

            dateRangeVo.setEndDateCompare(DateUtil.offsetDay(dateRangeVo.getStartDate(), -1));
            dateRangeVo.setStartDateCompare(DateUtil.offsetMonth(dateRangeVo.getEndDateCompare(), -12));
        }

        return null;
    }
}
