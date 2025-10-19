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

class ArrayHelperTest {


    @Test
        // 测试 isArray 方法的正常情况
    void testIsArray_Normal() {
        int[] intArray = {1, 2, 3};
        assertTrue(ArrayHelper.isArray(intArray));
    }

    @Test
        // 测试 isArray 方法的空对象情况
    void testIsArray_Null() {
        assertFalse(ArrayHelper.isArray(null));
    }

    @Test
        // 测试 isArray 方法的非数组对象情况
    void testIsArray_NotArray() {
        assertFalse(ArrayHelper.isArray(new Object()));
        assertFalse(ArrayHelper.isArray(List.of(1, 2, 3)));
    }

    @Test
        // 测试 implode 方法的空分隔符情况
    void testImplode_EmptyDelimiter() {
        String[] arr = {"a", "b", "c"};
        assertEquals("abc", ArrayHelper.implode(arr, ""));
    }

    @Test
        // 测试 implode 方法的 null 列表情况
    void testImplode_NullList() {
        var actual = ArrayHelper.implode(null, ",");
        assertNull(actual);
    }

    @Test
    void testToList() {
        Integer[] integerArray = {1, 2, 3, 4, 5};
        List<Integer> expectedList = Arrays.asList(integerArray);
        List<Integer> resultList = ArrayHelper.toList(integerArray);
        assertEquals(expectedList, resultList, "转换为列表失败");

        String[] stringArray = {"a", "b", "c"};
        List<String> expectedStringList = Arrays.asList(stringArray);
        List<String> resultStringList = ArrayHelper.toList(stringArray);
        assertEquals(expectedStringList, resultStringList, "转换为字符串列表失败");

        // 测试空数组的情况
        Object[] emptyArray = {};
        List<Object> expectedEmptyList = Arrays.asList(emptyArray);
        List<Object> resultEmptyList = ArrayHelper.toList(emptyArray);
        assertEquals(expectedEmptyList, resultEmptyList, "转换为空列表失败");
    }

    @Test
    void testFromList() {
        List<Integer> integerList = Arrays.asList(1, 2, 3, 4, 5);
        Object[] expectedArray = integerList.toArray();
        Object[] resultArray = ArrayHelper.fromList(integerList, Integer.class);
        assertArrayEquals(expectedArray, resultArray, "转换为数组失败");

        List<String> stringList = Arrays.asList("a", "b", "c");
        String[] expectedStringArray = stringList.toArray(new String[0]);
        String[] resultStringArray = ArrayHelper.fromList(stringList, String.class);
        assertArrayEquals(expectedStringArray, resultStringArray, "转换为字符串数组失败");

        // 测试空列表的情况
        List<Object> emptyList = List.of();
        Object[] expectedEmptyArray = emptyList.toArray();
        Object[] resultEmptyArray = ArrayHelper.fromList(emptyList, Object.class);
        assertArrayEquals(expectedEmptyArray, resultEmptyArray, "转换为空数组失败");
    }

    @Test
    void testBoxInt() {
        int[] primitiveArray = {1, 2, 3};
        Integer[] boxedArray = ArrayHelper.box(primitiveArray);
        assertArrayEquals(primitiveArray, Arrays.stream(boxedArray).mapToInt(Integer::intValue).toArray());
    }

    @Test
    void testBoxLong() {
        long[] primitiveArray = {1L, 2L, 3L};
        Long[] boxedArray = ArrayHelper.box(primitiveArray);
        assertArrayEquals(primitiveArray, Arrays.stream(boxedArray).mapToLong(Long::longValue).toArray());
    }

    @Test
    void testBoxDouble() {
        double[] primitiveArray = {1.0, 2.0, 3.0};
        Double[] boxedArray = ArrayHelper.box(primitiveArray);
        assertArrayEquals(primitiveArray, Arrays.stream(boxedArray).mapToDouble(Double::doubleValue).toArray());
    }

    @Test
    void testUnboxInt() {
        Integer[] referenceArray = {1, 2, 3};
        int[] primitiveArray = ArrayHelper.unbox(referenceArray);
        assertArrayEquals(primitiveArray, Arrays.stream(referenceArray).mapToInt(Integer::intValue).toArray());
    }

    @Test
    void testUnboxLong() {
        Long[] referenceArray = {1L, 2L, 3L};
        long[] primitiveArray = ArrayHelper.unbox(referenceArray);
        assertArrayEquals(primitiveArray, Arrays.stream(referenceArray).mapToLong(Long::longValue).toArray());
    }

    @Test
    void testUnboxDouble() {
        Double[] referenceArray = {1.0, 2.0, 3.0};
        double[] primitiveArray = ArrayHelper.unbox(referenceArray);
        assertArrayEquals(primitiveArray, Arrays.stream(referenceArray).mapToDouble(Double::doubleValue).toArray());
    }

    @Test
    void testBoxEmptyInt() {
        int[] primitiveArray = {};
        Integer[] boxedArray = ArrayHelper.box(primitiveArray);
        assertArrayEquals(primitiveArray, Arrays.stream(boxedArray).mapToInt(Integer::intValue).toArray());
    }

    @Test
    void testBoxEmptyLong() {
        long[] primitiveArray = {};
        Long[] boxedArray = ArrayHelper.box(primitiveArray);
        assertArrayEquals(primitiveArray, Arrays.stream(boxedArray).mapToLong(Long::longValue).toArray());
    }

    @Test
    void testBoxEmptyDouble() {
        double[] primitiveArray = {};
        Double[] boxedArray = ArrayHelper.box(primitiveArray);
        assertArrayEquals(primitiveArray, Arrays.stream(boxedArray).mapToDouble(Double::doubleValue).toArray());
    }

    @Test
    void testUnboxEmptyInt() {
        Integer[] referenceArray = {};
        int[] primitiveArray = ArrayHelper.unbox(referenceArray);
        // noinspection all
        assertArrayEquals(primitiveArray, Arrays.stream(referenceArray).mapToInt(Integer::intValue).toArray());
    }

    @Test
    void testUnboxEmptyLong() {
        Long[] referenceArray = {};
        long[] primitiveArray = ArrayHelper.unbox(referenceArray);
        // noinspection all
        assertArrayEquals(primitiveArray, Arrays.stream(referenceArray).mapToLong(Long::longValue).toArray());
    }

    @Test
    void testUnboxEmptyDouble() {
        Double[] referenceArray = {};
        double[] primitiveArray = ArrayHelper.unbox(referenceArray);
        // noinspection all
        assertArrayEquals(primitiveArray, Arrays.stream(referenceArray).mapToDouble(Double::doubleValue).toArray());
    }

    @Test
    void testBoxNullInt() {
        Integer[] actual = ArrayHelper.box((int[]) null);
        assertArrayEquals(new Integer[]{}, actual);
    }

    @Test
    void testBoxNullLong() {
        Long[] actual = ArrayHelper.box((long[]) null);
        assertArrayEquals(new Long[]{}, actual);
    }

    @Test
    void testBoxNullDouble() {
        Double[] actual = ArrayHelper.box((double[]) null);
        assertArrayEquals(new Double[]{}, actual);
    }

    @Test
    void testUnboxNullInt() {
        int[] actual = ArrayHelper.unbox((Integer[]) null);
        assertArrayEquals(new int[]{}, actual);
    }

    @Test
    void testUnboxNullLong() {
        long[] actual = ArrayHelper.unbox((Long[]) null);
        assertArrayEquals(new long[]{}, actual);
    }

    @Test
    void testUnboxNullDouble() {
        double[] actual = ArrayHelper.unbox((Double[]) null);
        assertArrayEquals(new double[]{}, actual);
    }

    @Test
    void testGetWithDefaultValue() {
        // 测试用例：正常情况
        String[] arr1 = {"apple", "banana", "cherry"};
        assertEquals("banana", ArrayHelper.get(arr1, 1, "default"));

        // 测试用例：索引小于0
        assertEquals("default", ArrayHelper.get(arr1, -1, "default"));

        // 测试用例：索引大于数组长度
        assertEquals("default", ArrayHelper.get(arr1, 3, "default"));

        // 测试用例：数组为null
        // noinspection all
        assertNull(ArrayHelper.get((String[]) null, 0, null));

        // 测试用例：数组为null，且defaultValue不为null
        assertEquals("default", ArrayHelper.get(null, 0, "default"));
    }

    @Test
    void testGetWithoutDefaultValue() {
        // 测试用例：正常情况
        Integer[] arr1 = {1, 2, 3};
        assertEquals(2, ArrayHelper.get(arr1, 1));

        // 测试用例：索引小于0
        var defaultValue1 = (Integer) ObjectHelper.getDefaultValue(arr1.getClass().getComponentType());
        assertEquals(defaultValue1, ArrayHelper.get(arr1, -1));

        // 测试用例：索引大于数组长度
        var defaultValue2 = (Integer) ObjectHelper.getDefaultValue(arr1.getClass().getComponentType());
        assertEquals(defaultValue2, ArrayHelper.get(arr1, 3));

        // 测试用例：数组为null
        var defaultValue3 = (Integer) ObjectHelper.getDefaultValue(arr1.getClass().getComponentType());
        assertEquals(defaultValue3, ArrayHelper.get(null, 0));
    }
}

