/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : ObjectHelper.java
 * @time     : 17:20:26
 * @date     : 2025/10/07
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

public class ObjectHelper {
    /**
     * 所有基本类型的包装类（共8个）
     */
    public static final Set<Class<?>> AllWrapperTypes = Set.of(
            Byte.class,
            Short.class,
            Integer.class,
            Long.class,
            Float.class,
            Double.class,
            Boolean.class,
            Character.class
    );

    /**
     * 所有基本类型(共8个)
     */
    public static final Set<Class<?>> AllPrimitiveTypes = Set.of(
            byte.class,
            short.class,
            int.class,
            long.class,
            float.class,
            double.class,
            boolean.class,
            char.class
    );

    private ObjectHelper() {
    }


    // +--------------------------------------------------------------------------
    // |:REMARK::::::| 判断对象是否为基本类型
    // ---------------------------------------------------------------------------
    // |:DESCRIPTION:| JAVA中有8个基本类型（byte short int long float double char boolean；不包括String）
    // +--------------------------------------------------------------------------

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(int value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(long value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(double value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(float value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(boolean value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(byte value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(char value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(short value) {// NOSONAR
        return true; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isPrimitiveType(Object value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 检查Class对象是否表示基本类型
     */
    @Contract(pure = true)
    public static boolean isPrimitiveType(Class<?> clazz) {
        if (clazz == null) {
            return false;
        }

        return clazz.isPrimitive();
    }

    /**
     * 检查对象是否是基本类型的包装类实例
     */
    public static boolean isWrapperType(int obj) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isWrapperType(long value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isWrapperType(double value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isWrapperType(float value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isWrapperType(boolean value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isWrapperType(byte value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isWrapperType(char value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 判断变量是否为基本类型
     *
     * @param value 待判断的变量
     * @return true：基本类型；false：非基本类型
     */
    public static boolean isWrapperType(short value) {// NOSONAR
        return false; // NOSONAR
    }

    /**
     * 检查对象是否为（基本类型的）包装类型的实例
     */
    public static boolean isWrapperType(Object obj) {
        if (obj == null) {
            return false;
        }

        return obj instanceof Integer
                || obj instanceof Long
                || obj instanceof Double
                || obj instanceof Float
                || obj instanceof Boolean
                || obj instanceof Byte
                || obj instanceof Character
                || obj instanceof Short;
    }

    /**
     * 检查对象是否是基本类型的包装类实例
     */
    public static boolean isWrapperType(Class<?> clazz) {
        return clazz != null && AllWrapperTypes.contains(clazz);
    }

    /**
     * 检查Class对象是否表示基本类型或其包装类
     */
    @Contract(pure = true)
    public static boolean isPrimitiveOrWrapper(Class<?> clazz) {
        if (clazz == null) {
            return false;
        }

        return isPrimitiveType(clazz) || isWrapperType(clazz);
    }


    ///**
    // * 获取各类型对应的默认值
    // */
    //@Nullable
    //@Contract(pure = true)
    //public static <T> T getDefaultValue(Class<T> clazz) {
    //
    //    if (clazz == int.class) return clazz.cast(0);
    //    if (clazz == long.class) return clazz.cast(0L);
    //    if (clazz == double.class) return clazz.cast(0.0);
    //    if (clazz == float.class) return clazz.cast(0.0f);
    //    if (clazz == boolean.class) return clazz.cast(false);
    //    if (clazz == byte.class) return clazz.cast((byte) 0);
    //    if (clazz == char.class) return clazz.cast('\u0000');
    //    if (clazz == short.class) return clazz.cast((short) 0);
    //
    //    // 引用类型默认返回null
    //    return null;
    //}

    /**
     * 获取各类型对应的默认值
     */
    @Nullable
    @Contract(pure = true)
    public static Object getDefaultValue(Class<?> clazz) {
        if (clazz == int.class) return 0;
        if (clazz == long.class) return 0L;
        if (clazz == double.class) return 0.0;
        if (clazz == float.class) return 0.0f;
        if (clazz == boolean.class) return false;
        if (clazz == byte.class) return (byte) 0;
        if (clazz == char.class) return '\u0000';
        if (clazz == short.class) return (short) 0;

        // 引用类型默认返回null
        return null;
    }

    /**
     * 判断两个对象是否相等
     *
     * @param value1 对象1
     * @param value2 对象2
     * @return true: 对象相等; false: 对象不相等
     */
    public static boolean equals(Object value1, Object value2) {
        return Objects.equals(value1, value2);
    }

    /**
     * 判断给定的的对象是否为空（empty的别名）
     *
     * @param obj 待判断的对象
     * @return true：对象为空；false：对象不为空
     */
    public static boolean isEmpty(Object obj) {
        return empty(obj);
    }

    /**
     * 判断给定的的对象是否为非空
     *
     * @param obj 待判断的对象
     * @return true：对象为非空；false：对象不为非空
     */
    public static boolean isNotEmpty(Object obj) {
        return !empty(obj);
    }

    /**
     * 判断给定的的对象是否为空
     *
     * @param obj 待判断的对象
     * @param <T> 变量类型
     * @return true：对象为空；false：对象不为空
     */
    public static <T> boolean empty(T obj) {
        return switch (obj) {
            case null -> true;
            case String str -> str.isEmpty();
            case Object[] arr -> arr.length == 0;
            case Collection<?> col -> col.isEmpty();
            default -> false;
        };
    }

    public static boolean empty(int obj) {
        return obj == 0;
    }

    public static boolean empty(long obj) {
        return obj == 0L;
    }

    public static boolean empty(double obj) {
        return obj == 0.0;
    }

    public static boolean empty(float obj) {
        return obj == 0.0f;
    }

    public static boolean empty(boolean obj) {
        return !obj;
    }

    public static boolean empty(byte obj) {
        return obj == 0;
    }

    public static boolean empty(char obj) {
        return obj == '\u0000';
    }

    public static boolean empty(short obj) {
        return obj == 0;
    }
}
