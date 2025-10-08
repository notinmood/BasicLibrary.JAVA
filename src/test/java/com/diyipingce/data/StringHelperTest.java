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

import static org.junit.jupiter.api.Assertions.*;

class StringHelperTest {

    @Test
        // 测试反转字符串的正常情况
    void testReverseString正常情况() {
        assertEquals("cba", StringHelper.reverseString("abc"));
    }

    @Test
        // 测试反转空字符串
    void testReverseString空字符串() {
        assertEquals("", StringHelper.reverseString(""));
    }

    @Test
        // 测试反转null字符串
    void testReverseStringNull字符串() {
        assertNull(StringHelper.reverseString(null));
    }

    @Test
        // 测试implode正常情况
    void testImplode正常情况() {
        assertEquals("a,b,c", StringHelper.implode(new String[]{"a", "b", "c"}, ","));
    }

    @Test
        // 测试implode空数组
    void testImplode空数组() {
        assertEquals("", StringHelper.implode(new String[]{}, ","));
    }

    @Test
        // 测试implode一个元素的数组
    void testImplode一个元素的数组() {
        assertEquals("a", StringHelper.implode(new String[]{"a"}, ","));
    }

    @Test
        // 测试implode null数组
    void testImplodeNull数组() {
        assertNull(StringHelper.implode(null, ","));
    }

    @Test
        // 测试implode null分隔符
    void testImplodeNull分隔符() {
        assertEquals("abc", StringHelper.implode(new String[]{"a", "b", "c"}, null));
    }

    @Test
        // 测试explode正常情况
    void testExplode正常情况() {
        assertArrayEquals(new String[]{"a", "b", "c"}, StringHelper.explode("a,b,c", ","));
    }

    @Test
        // 测试explode空字符串
    void testExplode空字符串() {
        assertArrayEquals(new String[]{""}, StringHelper.explode("", ","));
    }

    @Test
        // 测试explode null字符串
    void testExplodeNull字符串() {
        assertArrayEquals(new String[0], StringHelper.explode(null, ","));
    }

    @Test
        // 测试explode null分隔符
    void testExplodeNull分隔符() {
        assertArrayEquals(new String[]{"a,b,c"}, StringHelper.explode("a,b,c", null));
    }

    @Test
        // 测试explode一个元素的字符串
    void testExplode一个元素的字符串() {
        assertArrayEquals(new String[]{"abc"}, StringHelper.explode("abc", ","));
    }

    @Test
        // 测试explode分隔符在字符串的开头
    void testExplode分隔符在字符串开头() {
        assertArrayEquals(new String[]{"", "b", "c"}, StringHelper.explode(",b,c", ","));
    }

    @Test
        // 测试explode分隔符在字符串的结尾
    void testExplode分隔符在字符串结尾() {
        assertArrayEquals(new String[]{"a", "b"}, StringHelper.explode("a,b,", ","));
    }

    @Test
        // 测试explode连续的分隔符
    void testExplode连续的分隔符() {
        assertArrayEquals(new String[]{"a", "", "b", "", "c"}, StringHelper.explode("a,,b,,c", ","));
    }


    @Test
    void testLowerCaseFirstLetter() {
        assertEquals("hello", StringHelper.lowerCaseFirstLetter("Hello"));
        assertEquals("world", StringHelper.lowerCaseFirstLetter("World"));
        assertEquals("java", StringHelper.lowerCaseFirstLetter("Java"));
        assertEquals("", StringHelper.lowerCaseFirstLetter(""));
        assertNull(StringHelper.lowerCaseFirstLetter(null));
        assertEquals("123ABC", StringHelper.lowerCaseFirstLetter("123ABC"));
        assertEquals("h", StringHelper.lowerCaseFirstLetter("H"));
    }

    @Test
    void testUpperCaseFirstLetter() {
        assertEquals("Hello", StringHelper.upperCaseFirstLetter("hello"));
        assertEquals("World", StringHelper.upperCaseFirstLetter("world"));
        assertEquals("Java", StringHelper.upperCaseFirstLetter("java"));
        assertEquals("", StringHelper.upperCaseFirstLetter(""));
        assertNull(StringHelper.upperCaseFirstLetter(null));
        assertEquals("123abc", StringHelper.upperCaseFirstLetter("123abc"));
        assertEquals("H", StringHelper.upperCaseFirstLetter("h"));
    }


}
