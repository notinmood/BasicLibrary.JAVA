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
}
