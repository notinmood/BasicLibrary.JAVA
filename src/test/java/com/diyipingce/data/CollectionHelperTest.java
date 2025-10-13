/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : CollectionHelperTest.java
 * @time     : 10:07:07
 * @date     : 2025/10/10
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: 测试 CollectionHelper 类中的方法
 */

package com.diyipingce.data;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollectionHelperTest {

    @Test
        // 测试空集合
    void testIsEmpty_withEmptyCollection() {
        // noinspection all
        Collection<String> emptyCollection = new ArrayList<>();
        assertTrue(CollectionHelper.isEmpty(emptyCollection));
    }

    @Test
        // 测试非空集合
    void testIsEmpty_withNonEmptyCollection() {
        //Collection<String> nonEmptyCollection = Arrays.asList("element");
        Collection<String> nonEmptyCollection = List.of("element");
        assertFalse(CollectionHelper.isEmpty(nonEmptyCollection));
    }

    @Test
        // 测试 null 集合
    void testIsEmpty_withNullCollection() {
        // noinspection all
        assertTrue(CollectionHelper.isEmpty(null));
    }

    @Test
        // 测试空集合
    void testIsNotEmpty_withEmptyCollection() {
        // noinspection all
        Collection<String> emptyCollection = new ArrayList<>();
        assertFalse(CollectionHelper.isNotEmpty(emptyCollection));
    }

    @Test
        // 测试非空集合
    void testIsNotEmpty_withNonEmptyCollection() {
        // noinspection all
        Collection<String> nonEmptyCollection = Arrays.asList("element");
        assertTrue(CollectionHelper.isNotEmpty(nonEmptyCollection));
    }

    @Test
        // 测试 null 集合
    void testIsNotEmpty_withNullCollection() {
        // noinspection all
        assertFalse(CollectionHelper.isNotEmpty(null));
    }
}
