/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : Z01单元测试各种测试场景.java
 * @time     : 15:26:52
 * @date     : 2025/10/13
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class Z01单元测试各种测试场景 { // NOSONAR
    @Test
    void test_判断相等() {
        String[] myArray = {"Tengzhou", "beijing"};

        var excepted = "Tengzhou";
        var actual = myArray[0];
        assertEquals(excepted, actual);

        excepted = "Beijing";
        actual = myArray[1];
        assertNotEquals(excepted, actual);
    }


    @Test
    void test_判断真假() {
        boolean[] booleanArray = {true, false};

        // noinspection all
        assertTrue(booleanArray[0]);
        // noinspection all
        assertFalse(booleanArray[1]);
    }

    @Test
    void test_判断Null() {
        LocalDateTime actual = null;

        // noinspection all
        assertNull(actual);
    }

    @Test
    void test_抛出异常() {
        assertThrows(ArithmeticException.class, () -> {
            // noinspection all
            var result = 2 / 0;
            System.out.println(result);
        });
    }

    //TODO:xiedali@2025/10/13 添加Mockito测试用例
}
