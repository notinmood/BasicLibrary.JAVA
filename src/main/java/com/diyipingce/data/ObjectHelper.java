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
     * 检查对象是否是基本类型的包装类实例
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
    public static <T> boolean isNotEmpty(T obj) {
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
