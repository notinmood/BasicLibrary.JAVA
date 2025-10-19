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
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class ObjectHelperTest {

    @Test
    void testIsPrimitiveTypeWithByte() {
        assertTrue(ObjectHelper.isPrimitiveType((byte) 1));
    }

    @Test
    void testIsPrimitiveTypeWithShort() {
        assertTrue(ObjectHelper.isPrimitiveType((short) 1));
    }

    @Test
    void testIsPrimitiveTypeWithInt() {
        assertTrue(ObjectHelper.isPrimitiveType(1));
    }

    @Test
    void testIsPrimitiveTypeWithLong() {
        assertTrue(ObjectHelper.isPrimitiveType(1L));
    }

    @Test
    void testIsPrimitiveTypeWithFloat() {
        assertTrue(ObjectHelper.isPrimitiveType(1.0f));
    }

    @Test
    void testIsPrimitiveTypeWithDouble() {
        assertTrue(ObjectHelper.isPrimitiveType(1.0));
    }

    @Test
    void testIsPrimitiveTypeWithChar() {
        assertTrue(ObjectHelper.isPrimitiveType('a'));
    }

    @Test
    void testIsPrimitiveTypeWithBoolean() {
        assertTrue(ObjectHelper.isPrimitiveType(true));
    }

    @Test
    void testIsPrimitiveTypeWithObject() {
        assertFalse(ObjectHelper.isPrimitiveType(new Object()));
    }

    @Test
    void testIsPrimitiveTypeWithNull() {
        assertFalse(ObjectHelper.isPrimitiveType(null));
    }

    @Test
    void testIsPrimitiveTypeWithString() {
        assertFalse(ObjectHelper.isPrimitiveType("Hello"));
    }

    // 测试 isPrimitiveType 方法
    @Test
    void testIsPrimitiveType() {
        assertTrue(ObjectHelper.isPrimitiveType(int.class));
        assertTrue(ObjectHelper.isPrimitiveType(long.class));
        assertTrue(ObjectHelper.isPrimitiveType(double.class));
        assertTrue(ObjectHelper.isPrimitiveType(float.class));
        assertTrue(ObjectHelper.isPrimitiveType(boolean.class));
        assertTrue(ObjectHelper.isPrimitiveType(byte.class));
        assertTrue(ObjectHelper.isPrimitiveType(char.class));
        assertTrue(ObjectHelper.isPrimitiveType(short.class));

        assertFalse(ObjectHelper.isPrimitiveType(Integer.class));
        assertFalse(ObjectHelper.isPrimitiveType(Long.class));
        assertFalse(ObjectHelper.isPrimitiveType(Double.class));
        assertFalse(ObjectHelper.isPrimitiveType(Float.class));
        assertFalse(ObjectHelper.isPrimitiveType(Boolean.class));
        assertFalse(ObjectHelper.isPrimitiveType(Byte.class));
        assertFalse(ObjectHelper.isPrimitiveType(Character.class));
        assertFalse(ObjectHelper.isPrimitiveType(Short.class));
        assertFalse(ObjectHelper.isPrimitiveType(String.class));
    }

    // 测试 isWrapperType 方法
    @Test
    void testIsWrapperType() {
        assertTrue(ObjectHelper.isWrapperType((Integer) 0));
        assertTrue(ObjectHelper.isWrapperType((Long) 0L));
        assertTrue(ObjectHelper.isWrapperType((Double) 0.0));
        assertTrue(ObjectHelper.isWrapperType((Float) 0.0f));
        assertTrue(ObjectHelper.isWrapperType(Boolean.FALSE));
        assertTrue(ObjectHelper.isWrapperType((Byte) (byte) 0));
        assertTrue(ObjectHelper.isWrapperType((Character) 'a'));
        assertTrue(ObjectHelper.isWrapperType((Short) (short) 0));

        // noinspection all
        assertFalse(ObjectHelper.isWrapperType(null));

        assertFalse(ObjectHelper.isWrapperType(0));
        assertFalse(ObjectHelper.isWrapperType(0L));
        assertFalse(ObjectHelper.isWrapperType(0.0));
        assertFalse(ObjectHelper.isWrapperType(0.0f));
        assertFalse(ObjectHelper.isWrapperType(false));
        assertFalse(ObjectHelper.isWrapperType((byte) 0));
        assertFalse(ObjectHelper.isWrapperType('a'));
        assertFalse(ObjectHelper.isWrapperType((short) 0));
        assertFalse(ObjectHelper.isWrapperType("string"));
    }

    @Test
    void testIsWrapperTypeWithByte() {
        assertTrue(ObjectHelper.isWrapperType(Byte.class));
    }

    @Test
    void testIsWrapperTypeWithShort() {
        assertTrue(ObjectHelper.isWrapperType(Short.class));
    }

    @Test
    void testIsWrapperTypeWithInteger() {
        assertTrue(ObjectHelper.isWrapperType(Integer.class));
    }

    @Test
    void testIsWrapperTypeWithLong() {
        assertTrue(ObjectHelper.isWrapperType(Long.class));
    }

    @Test
    void testIsWrapperTypeWithFloat() {
        assertTrue(ObjectHelper.isWrapperType(Float.class));
    }

    @Test
    void testIsWrapperTypeWithDouble() {
        assertTrue(ObjectHelper.isWrapperType(Double.class));
    }

    @Test
    void testIsWrapperTypeWithBoolean() {
        assertTrue(ObjectHelper.isWrapperType(Boolean.class));
    }

    @Test
    void testIsWrapperTypeWithCharacter() {
        assertTrue(ObjectHelper.isWrapperType(Character.class));
    }

    @Test
    void testIsWrapperTypeWithNonWrapper() {
        assertFalse(ObjectHelper.isWrapperType(String.class));
    }

    @Test
    void testIsWrapperTypeWithNull() {
        // noinspection all
        assertFalse(ObjectHelper.isWrapperType(null));
    }

    // 测试 isPrimitiveOrWrapper 方法
    @Test
    void testIsPrimitiveOrWrapper() {
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(int.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(long.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(double.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(float.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(boolean.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(byte.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(char.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(short.class));

        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Integer.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Long.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Double.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Float.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Boolean.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Byte.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Character.class));
        assertTrue(ObjectHelper.isPrimitiveOrWrapper(Short.class));

        assertFalse(ObjectHelper.isPrimitiveOrWrapper(String.class));
        assertFalse(ObjectHelper.isPrimitiveOrWrapper(Object.class));
    }

    @Test
    void testGetDefaultValueForInt() {
        assertEquals(0, ObjectHelper.getDefaultValue(int.class));
    }

    @Test
    void testGetDefaultValueForLong() {
        assertEquals(0L, ObjectHelper.getDefaultValue(long.class));
    }

    @Test
    void testGetDefaultValueForDouble() {
        assertEquals(0.0, ObjectHelper.getDefaultValue(double.class));
    }

    @Test
    void testGetDefaultValueForFloat() {
        assertEquals(0.0f, ObjectHelper.getDefaultValue(float.class));
    }

    @Test
    void testGetDefaultValueForBoolean() {
        assertEquals(false, ObjectHelper.getDefaultValue(boolean.class));
    }

    @Test
    void testGetDefaultValueForByte() {
        assertEquals((byte) 0, ObjectHelper.getDefaultValue(byte.class));
    }

    @Test
    void testGetDefaultValueForChar() {
        assertEquals('\u0000', ObjectHelper.getDefaultValue(char.class));
    }

    @Test
    void testGetDefaultValueForShort() {
        assertEquals((short) 0, ObjectHelper.getDefaultValue(short.class));
    }

    @Test
    void testGetDefaultValueForReferenceType() {
        assertNull(ObjectHelper.getDefaultValue(String.class));
    }

    @Test
    void testEmptyWithNull() {
        assertTrue(ObjectHelper.empty(null));
    }

    @Test
    void testEmptyWithEmptyString() {
        assertTrue(ObjectHelper.empty(""));
    }

    @Test
    void testEmptyWithNonEmptyString() {
        assertFalse(ObjectHelper.empty("hello"));
    }

    @Test
    void testEmptyWithEmptyArray() {
        assertTrue(ObjectHelper.empty(new Object[]{}));
    }

    @Test
    void testEmptyWithNonEmptyArray() {
        assertFalse(ObjectHelper.empty(new Object[]{1}));
    }

    @Test
    void testEmptyWithEmptyCollection() {
        assertTrue(ObjectHelper.empty(new ArrayList<>()));
    }

    @Test
    void testEmptyWithNonEmptyCollection() {
        Collection<String> col = new ArrayList<>();
        col.add("hello");
        assertFalse(ObjectHelper.empty(col));
    }

    @Test
    void testEmptyWithNonCollectionObject() {
        assertFalse(ObjectHelper.empty(new Object()));
    }

    @Test
    void testEmptyWithPrimitiveType() {
        int i = 0;
        int j = 1;
        assertTrue(ObjectHelper.empty(i));
        assertFalse(ObjectHelper.empty(j));

        assertTrue(ObjectHelper.empty((short) 0));
        assertFalse(ObjectHelper.empty((short) 1));

        assertTrue(ObjectHelper.empty((byte) 0));
        assertFalse(ObjectHelper.empty((byte) 1));

        assertFalse(ObjectHelper.empty(' '));
        assertFalse(ObjectHelper.empty('a'));
        assertFalse(ObjectHelper.empty((char) ' '));
        assertFalse(ObjectHelper.empty((char) 'a'));

        // noinspection all
        assertFalse(ObjectHelper.empty(true));
        // noinspection all
        assertTrue(ObjectHelper.empty(false));
        // noinspection all
        assertFalse(ObjectHelper.empty((boolean) true));
        // noinspection all
        assertTrue(ObjectHelper.empty((boolean) false));
    }
}
