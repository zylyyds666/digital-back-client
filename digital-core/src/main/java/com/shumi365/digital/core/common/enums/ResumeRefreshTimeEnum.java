package com.shumi365.digital.core.common.enums;

import lombok.Getter;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/**
 * 简历刷新时间枚举
 */
@Getter
public enum ResumeRefreshTimeEnum {
    YTN("YTN", "一天内", -1),
    STN("STN", "三天内", -3),
    YZN("YZN", "一周内", -7),
    YYN("YYN", "一个月内", -30),
    SYN("SYN", "三个月内", -90),
    BNN("BNN", "半年内", -182);


    private final String value;

    private final String description;

    private final Integer day;

    ResumeRefreshTimeEnum(String value, String description, Integer day) {
        this.value = value;
        this.description = description;
        this.day = day;
    }

    /**
     * 获取开始日期和结束日期
     *
     * @param value
     * @return
     */
    public static Map<String, String> getDateRangeByValue(String value) {
        Map<String, String> params = new HashMap<>();

        LocalDate today = LocalDate.now();
        // 获取当天的开始时间，即凌晨 00:00:00
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime data = LocalDateTime.of(today, LocalTime.MIN);
        // 获取当天的结束时间，即晚上 23:59:59
        LocalDateTime endTime = LocalDateTime.of(today, LocalTime.MAX);
        String endTimeStr = endTime.format(formatter);
        params.put("endTimeStr", endTimeStr);
        if (value.equals(ResumeRefreshTimeEnum.YTN.getValue())) {
            String startTimeStr = data.format(formatter);
            params.put("startTimeStr", startTimeStr);
        } else if (value.equals(ResumeRefreshTimeEnum.STN.getValue())) {

            String startTimeStr = getStartTimeStr(ResumeRefreshTimeEnum.STN.getDay());
            params.put("startTimeStr", startTimeStr);

        } else if (value.equals(ResumeRefreshTimeEnum.YZN.getValue())) {
            String startTimeStr = getStartTimeStr(ResumeRefreshTimeEnum.YZN.getDay());
            params.put("startTimeStr", startTimeStr);

        } else if (value.equals(ResumeRefreshTimeEnum.YYN.getValue())) {
            String startTimeStr = getStartTimeStr(ResumeRefreshTimeEnum.YYN.getDay());
            params.put("startTimeStr", startTimeStr);

        } else if (value.equals(ResumeRefreshTimeEnum.SYN.getValue())) {
            String startTimeStr = getStartTimeStr(ResumeRefreshTimeEnum.SYN.getDay());
            params.put("startTimeStr", startTimeStr);

        } else if (value.equals(ResumeRefreshTimeEnum.BNN.getValue())) {
            String startTimeStr = getStartTimeStr(ResumeRefreshTimeEnum.BNN.getDay());
            params.put("startTimeStr", startTimeStr);

        }
        return params;
    }

    //获取开始时间
    private static String getStartTimeStr(int numberOfDays) {
        Calendar calendar = Calendar.getInstance();
        // 将小时、分钟、秒数等字段重置为0（表示当天的开始）
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        calendar.add(Calendar.DATE, numberOfDays);

        SimpleDateFormat sdfStartTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String startTime = sdfStartTime.format(calendar.getTime());
        return startTime;
    }
}
