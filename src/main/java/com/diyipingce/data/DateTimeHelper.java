/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : DateTimeHelper.java
 * @time     : 16:37:03
 * @date     : 2025/10/07
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 日期时间帮助类
 */
public class DateTimeHelper {
    public static final String DATE_FMT_STR = "yyyy-MM-dd";
    public static final String TIME_FMT_STR = "HH:mm:ss";
    public static final String DATE_TIME_FMT_STR = "yyyy-MM-dd HH:mm:ss";
    public static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern(DATE_FMT_STR);
    public static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern(TIME_FMT_STR);
    public static final DateTimeFormatter DATE_TIME_FMT = DateTimeFormatter.ofPattern(DATE_TIME_FMT_STR);

    private DateTimeHelper() {
    }

    /**
     * 获取当前日期时间字符串
     *
     * @return 当前日期时间字符串
     */
    @NotNull
    public static String getString() {
        return getString(DATE_TIME_FMT_STR);
    }

    /**
     * 获取指定格式的当前日期时间字符串
     *
     * @param format 指定日期时间的格式
     * @return 当前日期时间字符串
     */
    @NotNull
    public static String getString(String format) {
        if (format == null || format.isEmpty()) {
            format = DATE_TIME_FMT_STR;
        }

        LocalDateTime ldt = LocalDateTime.now();
        return getString(ldt, format);
    }

    /**
     * 获取指定日期时间的字符串
     *
     * @param ld     本地日期
     * @param format 指定日期时间的格式
     * @return 指定日期时间的字符串
     */
    @NotNull
    public static String getString(LocalDate ld, String format) {
        if (ld == null) {
            ld = LocalDate.now();
        }
        if (format == null || format.isEmpty()) {
            format = DATE_TIME_FMT_STR;
        }

        LocalDateTime ldt = ld.atStartOfDay();      // 时间补上00:00:00，变成类似2025-10-13T00:00:00
        return getString(ldt, format);
    }

    /**
     * 获取指定日期时间的字符串
     *
     * @param ldt    本地日期时间
     * @param format 指定日期时间的格式
     * @return 指定日期时间的字符串
     */
    @NotNull
    public static String getString(LocalDateTime ldt, String format) {
        if (ldt == null) {
            ldt = LocalDateTime.now();
        }

        if (format == null || format.isEmpty()) {
            format = DATE_TIME_FMT_STR;
        }

        int year = ldt.getYear();
        int month = ldt.getMonthValue();      // 1~12
        int day = ldt.getDayOfMonth();
        int hour = ldt.getHour();
        int minute = ldt.getMinute();
        int second = ldt.getSecond();

        String year4LenStr = String.valueOf(year);
        String year2LenStr = year4LenStr.substring(2);
        String monthStr = StringHelper.padBefore(String.valueOf(month), '0', 2);
        String dayStr = StringHelper.padBefore(String.valueOf(day), '0', 2);
        String hourStr = StringHelper.padBefore(String.valueOf(hour), '0', 2);
        String minuteStr = StringHelper.padBefore(String.valueOf(minute), '0', 2);
        String secondStr = StringHelper.padBefore(String.valueOf(second), '0', 2);

        return format
                .replace("yyyy", year4LenStr)
                .replace("yy", year2LenStr)
                .replace("MM", monthStr)
                .replace("dd", dayStr)
                .replace("HH", hourStr)
                .replace("mm", minuteStr)
                .replace("ss", secondStr);
    }

}
