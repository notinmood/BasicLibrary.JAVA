/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : DateTimeHelperTest.java
 * @time     : 16:37:03
 * @date     : 2025/10/07
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: 测试 DateTimeHelper 类的各个方法
 */

package com.diyipingce.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class DateTimeHelperTest {

    @Mock
    private LocalDateTime mockLdt;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockLdt.getYear()).thenReturn(2025);
        when(mockLdt.getMonthValue()).thenReturn(10);
        when(mockLdt.getDayOfMonth()).thenReturn(13);
        when(mockLdt.getHour()).thenReturn(14);
        when(mockLdt.getMinute()).thenReturn(30);
        when(mockLdt.getSecond()).thenReturn(45);
    }

    @Test
    void testGetString() {
        // 调用方法
        String result = DateTimeHelper.getString();

        // 断言结果不为null
        assertNotNull(result, "返回值不应为null");

        // 验证格式是否正确
        String expectedFormat = "yyyy-MM-dd HH:mm:ss";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(expectedFormat);
        try {
            LocalDateTime.parse(result, formatter);
        } catch (DateTimeParseException e) {
            fail("返回值格式应符合预期: " + expectedFormat);
        }
    }

    @Test
    void testGetStringWithFormat_yyyyMMdd() {
        // 全格式
        String format = "yyyy-MM-dd HH:mm:ss";
        String regEx = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}";
        validFormat(format, regEx);

        // 欧美格式
        format = "dd-MM-yyyy HH:mm:ss";
        regEx = "\\d{2}-\\d{2}-\\d{4} \\d{2}:\\d{2}:\\d{2}";
        validFormat(format, regEx);

        // 自定义格式
        format = "yyyyMMddHHmm";
        regEx = "\\d{4}\\d{2}\\d{2}\\d{2}\\d{2}";
        validFormat(format, regEx);
    }

    private static void validFormat(String format, String regEx) {
        String result = DateTimeHelper.getString(format);

        // 验证格式是否正确
        System.out.println("──返回的结果为：───────────────────────────────────");
        System.out.println(result);
        // 断言结果不为null
        assertNotNull(result, "返回值不应为null");
        assertTrue(result.matches(regEx), "返回值格式应符合预期: " + format);
    }

    @Test
    void getString_默认格式_返回当前日期时间() {
        String result = DateTimeHelper.getString(mockLdt, DateTimeHelper.DATE_TIME_FMT_STR);
        assertEquals("2025-10-13 14:30:45", result);
    }

    @Test
    void getString_自定义格式_返回指定格式日期时间() {
        String result = DateTimeHelper.getString(mockLdt, "yy-MM-dd HH:mm:ss");
        assertEquals("25-10-13 14:30:45", result);
    }

    @Test
    void getString_只有日期_返回日期加默认时间() {
        LocalDate ld = LocalDate.of(2025, 10, 13);
        String result = DateTimeHelper.getString(ld, DateTimeHelper.DATE_TIME_FMT_STR);
        assertEquals("2025-10-13 00:00:00", result);
    }

    @Test
    void getString_只有时间_默认格式_返回当天日期加指定时间() {
        // 由于 LocalDateTime.now() 会获取当前时间，这里直接测试格式替换
        LocalTime lt = LocalTime.of(14, 30, 45);
        LocalDateTime ldt = LocalDateTime.of(LocalDate.now(), lt);
        String result = DateTimeHelper.getString(ldt, DateTimeHelper.DATE_TIME_FMT_STR);
        String expected = LocalDateTime.now().toLocalDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " 14:30:45";
        assertEquals(expected, result);
    }

    @Test
    void getString_各种自由格式_仅替换理解的部分() {
        String result = DateTimeHelper.getString(mockLdt, "mm-unsupported-format");
        assertEquals("30-unsupported-format", result);
    }

    @Test
    void getString_空格式_会返回默认格式() {
        String result = DateTimeHelper.getString(mockLdt, "");
        assertEquals("2025-10-13 14:30:45", result);
    }

    //@Test
    //void getString_空日期_抛出异常() {
    //    assertThrows(NullPointerException.class, () -> {
    //        DateTimeHelper.getString(null, DateTimeHelper.DATE_TIME_FMT_STR);
    //    });
    //}

    //@Test
    //void getString_空时间_抛出异常() {
    //    assertThrows(IllegalArgumentException.class, () -> {
    //        DateTimeHelper.getString(LocalDate.now(), null);
    //    });
    //}

    //@Test
    //void getString_空日期和时间_抛出异常() {
    //    assertThrows(NullPointerException.class, () -> {
    //        DateTimeHelper.getString(null, null);
    //    });
    //}

    @Test
    void getString_年份格式_yy_返回两位数年份() {
        String result = DateTimeHelper.getString(mockLdt, "yy");
        assertEquals("25", result);
    }

    @Test
    void getString_年份格式_yyyy_返回四位数年份() {
        String result = DateTimeHelper.getString(mockLdt, "yyyy");
        assertEquals("2025", result);
    }

    @Test
    void getString_月份格式_MM_返回两位数月份() {
        String result = DateTimeHelper.getString(mockLdt, "MM");
        assertEquals("10", result);
    }

    @Test
    void getString_日期格式_dd_返回两位数日期() {
        String result = DateTimeHelper.getString(mockLdt, "dd");
        assertEquals("13", result);
    }

    @Test
    void getString_小时格式_HH_返回两位数小时() {
        String result = DateTimeHelper.getString(mockLdt, "HH");
        assertEquals("14", result);
    }

    @Test
    void getString_分钟格式_mm_返回两位数分钟() {
        String result = DateTimeHelper.getString(mockLdt, "mm");
        assertEquals("30", result);
    }

    @Test
    void getString_秒格式_ss_返回两位数秒() {
        String result = DateTimeHelper.getString(mockLdt, "ss");
        assertEquals("45", result);
    }
}