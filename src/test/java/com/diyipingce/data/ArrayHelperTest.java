/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : ArrayHelperTest.java
 * @time     : 14:30:35
 * @date     : 2025/10/07
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayHelperTest {

    @Test
    void testImplode_HappyPath() { // NOSONAR
        // 测试正常情况
        List<String> arr = Arrays.asList("a", "b", "c");
        String delimiter = ",";
        assertEquals("a,b,c", ArrayHelper.implode(arr, delimiter));
    }

    @Test
    void testImplode_空列表() {
        // 测试空列表的情况
        List<String> arr = Collections.emptyList();
        String delimiter = ",";
        assertNull(ArrayHelper.implode(arr, delimiter));
    }

    @Test
    void testImplode_单个元素列表() {
        // 测试只包含一个元素的列表
        List<String> arr = Collections.singletonList("a");
        String delimiter = ",";
        assertEquals("a", ArrayHelper.implode(arr, delimiter));
    }

    @Test
    void testImplode_NullDelimiter() {
        // 测试分隔符为 null 的情况
        List<String> arr = Arrays.asList("a", "b", "c");
        assertEquals("abc", ArrayHelper.implode(arr, null));
    }

    @Test
    void testImplode_EmptyDelimiter() {
        // 测试分隔符为空字符串的情况
        List<String> arr = Arrays.asList("a", "b", "c");
        String delimiter = "";
        assertEquals("abc", ArrayHelper.implode(arr, delimiter));
    }

    @Test
    void testImplode_Null列表() {
        // 测试列表为 null 的情况
        String delimiter = ",";
        assertNull(ArrayHelper.implode(null, delimiter));
    }

    @Test
    void testImplode_不同类型的列表() {
        // 测试不同类型的列表
        List<Integer> arr = Arrays.asList(1, 2, 3);
        String delimiter = "-";
        assertEquals("1-2-3", ArrayHelper.implode(arr, delimiter));
    }
}

