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


import static org.junit.jupiter.api.Assertions.*;

class Z01单元测试各种测试场景 { // NOSONAR

    @Test
    void test_抛出异常() {
        assertThrows(ArithmeticException.class, () -> {
            // noinspection all
            var result = 2 / 0;
            System.out.println(result);
        });
    }
}
