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

public class ObjectHelper {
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
     * 判断给定的的对象是否为空（empty的别名）
     *
     * @param obj 待判断的对象
     * @param <T> 变量类型
     * @return true：对象为空；false：对象不为空
     */
    public static <T> boolean isEmpty(T obj) {
        return empty(obj);
    }

    /**
     * 判断给定的的对象是否为非空
     *
     * @param obj 待判断的对象
     * @param <T> 变量类型
     * @return true：对象为非空；false：对象不为非空
     */
    public static <T> boolean notEmpty(T obj) {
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
        // noinspection all
        if (obj == null) {
            return true;
        }

        if (obj instanceof String str) {
            return str.isEmpty();
        }

        if (obj instanceof Object[] arr) {
            return arr.length == 0;
        }

        if (obj instanceof Collection<?> col) {
            return col.isEmpty();
        }

        return false;
    }

}
