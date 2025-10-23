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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StringHelperTest {
    @Test
    void testSingle() {
        assertTrue(StringHelper.isEndsWith("abc", ""));
    }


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

    // 测试 isEndsWith 方法
    @Test
    void testIsEndsWith() {
        // 测试参数为空的情况
        // noinspection all
        assertFalse(StringHelper.isEndsWith(null, "abc"));
        // noinspection all
        assertFalse(StringHelper.isEndsWith("abc", (String[]) null));
        // noinspection all
        assertTrue(StringHelper.isEndsWith("abc", new String[0]));

        // 测试常规情况
        assertTrue(StringHelper.isEndsWith("hello world", "world"));
        assertFalse(StringHelper.isEndsWith("hello world", "hello"));
        assertTrue(StringHelper.isEndsWith("hello world", "hello", "world"));
        assertFalse(StringHelper.isEndsWith("hello world", "test", "sample"));

        // 测试空字符串的情况
        assertTrue(StringHelper.isEndsWith("", ""));
        assertFalse(StringHelper.isEndsWith("", "abc"));
        assertTrue(StringHelper.isEndsWith("abc", ""));

        // 测试大小写敏感
        assertFalse(StringHelper.isEndsWith("Hello World", "world"));
        assertTrue(StringHelper.isEndsWith("Hello World", "World"));
    }


    // 测试 isStartsWith 方法
    @Test
    void testIsStartsWith() {
        // 测试参数为空的情况
        // noinspection all
        assertFalse(StringHelper.isStartsWith(null, "abc"));
        // noinspection all
        assertFalse(StringHelper.isStartsWith("abc", (String[]) null));
        // noinspection all
        assertTrue(StringHelper.isStartsWith("abc", new String[0]));

        // 测试常规情况
        assertTrue(StringHelper.isStartsWith("hello world", "hello"));
        assertFalse(StringHelper.isStartsWith("hello world", "world"));
        assertTrue(StringHelper.isStartsWith("hello world", "hello", "world"));
        assertFalse(StringHelper.isStartsWith("hello world", "test", "sample"));

        // 测试空字符串的情况
        assertTrue(StringHelper.isStartsWith("", ""));
        assertFalse(StringHelper.isStartsWith("", "abc"));
        assertTrue(StringHelper.isStartsWith("abc", ""));

        // 测试大小写敏感
        assertFalse(StringHelper.isStartsWith("Hello World", "hello"));
        assertTrue(StringHelper.isStartsWith("Hello World", "Hello"));
    }

    @Test
    void testToIntWithNull() {
        assertEquals(0, StringHelper.toInt(null));
    }

    @Test
    void testToIntWithValidString() {
        assertEquals(123, StringHelper.toInt("123"));
    }

    @Test
    void testToIntWithInvalidString() {
        assertEquals(0.0, StringHelper.toInt("abc"));
    }

    @Test
    void testToDoubleWithNull() {
        assertEquals(0.0, StringHelper.toDouble(null), 0.0);
    }

    @Test
    void testToDoubleWithValidString() {
        assertEquals(123.45, StringHelper.toDouble("123.45"), 0.0);
    }

    @Test
    void testToDoubleWithInvalidString() {
        assertEquals(0.0, StringHelper.toDouble("abc"));
    }

    @Test
    void testFromNumberWithZero() {
        assertEquals("0.0", StringHelper.fromNumber(0.0));
    }

    @Test
    void testFromNumberWithPositiveDouble() {
        assertEquals("123.45", StringHelper.fromNumber(123.45));
    }

    @Test
    void testFromNumberWithNegativeDouble() {
        assertEquals("-123.45", StringHelper.fromNumber(-123.45));
    }

    @Test
    void testFromNumberWithLargeDouble() {
        assertEquals("1.23456789E8", StringHelper.fromNumber(123456789.0));
    }

    @Test
    void testFromNumberWithSmallDouble() {
        assertEquals("1.23456789E-8", StringHelper.fromNumber(0.0000000123456789));
    }


    @Test
    void testPadBefore() {
        // 测试正常情况
        String original = "123";
        char padChar = '0';
        int wholeLength = 6;
        String expected = "000123";
        String result = StringHelper.padBefore(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");

        // 测试 original 长度大于 wholeLength 的情况
        original = "123456789";
        wholeLength = 5;
        expected = "123456789";
        result = StringHelper.padBefore(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");

        // 测试 original 长度等于 wholeLength 的情况
        original = "123456";
        wholeLength = 6;
        expected = "123456";
        result = StringHelper.padBefore(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");

        // 测试正常情况
        original = "123";
        padChar = 'X';
        wholeLength = 5;
        expected = "XX123";
        result = StringHelper.padBefore(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");
    }

    @Test
    void testPadAfter() {
        // 测试正常情况
        String original = "123";
        char padChar = '0';
        int wholeLength = 6;
        String expected = "123000";
        String result = StringHelper.padAfter(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");

        // 测试 original 长度大于 wholeLength 的情况
        original = "123456789";
        wholeLength = 5;
        expected = "123456789";
        result = StringHelper.padAfter(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");

        // 测试 original 长度等于 wholeLength 的情况
        original = "123456";
        wholeLength = 6;
        expected = "123456";
        result = StringHelper.padAfter(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");

        // 测试正常情况
        original = "123";
        padChar = 'Y';
        wholeLength = 7;
        expected = "123YYYY";
        result = StringHelper.padAfter(original, padChar, wholeLength);
        assertEquals(expected, result, "结果应符合预期");
    }

    @Test
    void testIsContains_singleSubstring() {
        assertTrue(StringHelper.isContains("Hello, world!", "world"));
        assertFalse(StringHelper.isContains("Hello, world!", "Java"));
    }

    @Test
    void testIsContains_multipleSubstrings() {
        assertTrue(StringHelper.isContains("Hello, world!", "Hello", "world"));
        assertTrue(StringHelper.isContains("Hello, world!", "world", "Java"));
        assertFalse(StringHelper.isContains("Hello, world!", "Java", "C++"));
    }

    @Test
    void testIsContains_emptyContent() {
        assertFalse(StringHelper.isContains("", "Hello"));
        assertFalse(StringHelper.isContains("", "Hello", "world"));
    }

    @Test
    void testIsContains_emptySubstrings() {
        assertTrue(StringHelper.isContains("Hello, world!", ""));
        assertTrue(StringHelper.isContains("Hello, world!", "", ""));
    }

    @Test
    void testIsContains_nullContent() {
        // noinspection all
        assertFalse(StringHelper.isContains(null, "Hello"));
        // noinspection all
        assertFalse(StringHelper.isContains(null, "Hello", "world"));
    }

    @Test
    void testIsContains_nullSubstrings() {
        // noinspection all
        assertFalse(StringHelper.isContains("Hello, world!", (String[]) null));
    }

    @Test
    void testIsContains_caseSensitive() {
        assertFalse(StringHelper.isContains("Hello, world!", "WORLD"));
        assertTrue(StringHelper.isContains("Hello, world!", "world"));
    }

    @Test
    void testIsBlank() {
        // noinspection all
        assertTrue(StringHelper.isBlank(null));
        assertTrue(StringHelper.isBlank(""));
        assertTrue(StringHelper.isBlank(" "));
        assertFalse(StringHelper.isBlank("Hello, world!"));
    }

    @Test
    void testIsEmpty() {
        // noinspection all
        assertTrue(StringHelper.isEmpty(null));
        assertTrue(StringHelper.isEmpty(""));
        assertFalse(StringHelper.isEmpty(" "));
        assertFalse(StringHelper.isEmpty("Hello, world!"));
    }

    @Test
    void testFormatWithMultiplePlaceholders() {
        String contentWithPlaceholder = "I like this {?}, do you known {?}";
        String[] realValueList = {"qingdao", "beijing"};
        String result = StringHelper.format(contentWithPlaceholder, realValueList);
        assertEquals("I like this qingdao, do you known beijing", result);
    }

    @Test
    void testFormatWithSinglePlaceholder() {
        String contentWithPlaceholder = "I live in {?}";
        String[] realValueList = {"Shanghai"};
        String result = StringHelper.format(contentWithPlaceholder, realValueList);
        assertEquals("I live in Shanghai", result);
    }

    @Test
    void testFormatWithNoPlaceholders() {
        String contentWithPlaceholder = "I love coding";
        String[] realValueList = {};
        String result = StringHelper.format(contentWithPlaceholder, realValueList);
        assertEquals("I love coding", result);
    }

    @Test
    void testFormatWithListInput() {
        String contentWithPlaceholder = "I like this {?}, do you known {?}";
        List<String> realValueList = Arrays.asList("qingdao", "beijing");
        String result = StringHelper.format(contentWithPlaceholder, realValueList);
        assertEquals("I like this qingdao, do you known beijing", result);
    }

    @Test
    void testFormatWithListInputAndSingleValue() {
        String contentWithPlaceholder = "I live in {?}";
        List<String> realValueList = List.of("Shanghai");
        String result = StringHelper.format(contentWithPlaceholder, realValueList);
        assertEquals("I live in Shanghai", result);
    }

    @Test
    void testFormatWithTooFewValues() {
        String contentWithPlaceholder = "I like this {?}, do you known {?}";
        String[] realValueList = {"qingdao"};
        String result = StringHelper.format(contentWithPlaceholder, realValueList);
        assertEquals("I like this qingdao, do you known ", result);
    }

    @Test
    void testFormatWithTooManyValues() {
        String contentWithPlaceholder = "I live in {?}";
        String[] realValueList = {"Shanghai", "Beijing"};
        String result = StringHelper.format(contentWithPlaceholder, realValueList);
        assertEquals("I live in Shanghai", result);
    }

    @Test
    void testEquals_DefaultCaseSensitive() {
        assertTrue(StringHelper.equals("Hello", "Hello"));
        assertFalse(StringHelper.equals("Hello", "hello"));
    }

    @Test
    void testEquals_IgnoreCase() {
        assertTrue(StringHelper.equals("Hello", "hello", true));
        assertTrue(StringHelper.equals("HELLO", "hello", true));
        assertTrue(StringHelper.equals("hello", "HELLO", true));
        assertFalse(StringHelper.equals("Hello", "world", true));
    }

    @Test
    void testEquals_NullValues() {
        assertTrue(StringHelper.equals(null, null));
        assertFalse(StringHelper.equals(null, "hello"));
        assertFalse(StringHelper.equals("hello", null));
    }

    @Test
    void testEquals_EmptyStrings() {
        assertTrue(StringHelper.equals("", ""));
        assertFalse(StringHelper.equals("", "hello"));
        assertFalse(StringHelper.equals("hello", ""));
    }

    @Test
    void testEquals_DefaultCaseSensitive_WithNulls() {
        assertFalse(StringHelper.equals("Hello", null));
        assertFalse(StringHelper.equals(null, "hello"));
        assertTrue(StringHelper.equals(null, null));
    }

    @Test
    void testEquals_IgnoreCase_WithNulls() {
        assertFalse(StringHelper.equals("Hello", null, true));
        assertFalse(StringHelper.equals(null, "hello", true));
        assertTrue(StringHelper.equals(null, null, true));
    }

    @Test
    void testEquals_IgnoreCase_WithEmptyStrings() {
        assertTrue(StringHelper.equals("", "", true));
        assertFalse(StringHelper.equals("", "hello", true));
        assertFalse(StringHelper.equals("hello", "", true));
    }

    @Test
    void testEquals_SpecialCharacters() {
        assertTrue(StringHelper.equals("!@#", "!@#"));
        assertFalse(StringHelper.equals("!@#", "!@# "));
        assertTrue(StringHelper.equals("!@#", "!@#", true));
    }

    @Test
    void testEquals_IgnoreCase_SpecialCharacters() {
        assertTrue(StringHelper.equals("!@#", "!@#", true));
        assertFalse(StringHelper.equals("!@#", "!@# ", true));
    }

    @Test
    void testEquals_WithNumbers() {
        assertTrue(StringHelper.equals("12345", "12345"));
        assertFalse(StringHelper.equals("12345", "123456"));
        assertFalse(StringHelper.equals("12345", "12345 "));
        assertTrue(StringHelper.equals("12345", "12345", true));
    }

    @Test
    void testEquals_IgnoreCase_WithNumbers() {
        assertTrue(StringHelper.equals("12345", "12345", true));
        assertFalse(StringHelper.equals("12345", "123456", true));
        assertFalse(StringHelper.equals("12345", "12345 ", true));
    }
}
