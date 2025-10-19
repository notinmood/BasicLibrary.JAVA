/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : ArrayHelper.java
 * @time     : 14:18:23
 * @date     : 2025/10/07
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;


public class ArrayHelper {
    private ArrayHelper() {
    }

    /**
     * 判断对象是否为数组
     *
     * @param obj 待判断的对象
     * @return true: 是数组，false: 不是数组
     */
    public static boolean isArray(Object obj) {
        return obj != null && obj.getClass().isArray();
    }

    /**
     * 将数组转成列表list
     *
     * @param arr 待转换的数组
     * @param <T> 数组元素类型
     * @return 转换后的列表
     */
    @NotNull
    public static <T> List<T> toList(T[] arr) {
        return ListHelper.fromArray(arr);
    }

    @NotNull
    @Contract(pure = true)
    public static <T> T[] fromList(@NotNull List<T> list, Class<T> clazz) {
        return ListHelper.toArray(list, clazz);
    }

    /**
     * 将数组转换为字符串，并用指定分隔符连接
     *
     * @param arr       待转换的数组
     * @param delimiter 分隔符
     * @return 转换后的字符串
     */
    public static <T> String implode(T[] arr, String delimiter) {
        List<Object> list = toList(arr);
        return ListHelper.implode(list, delimiter);
    }


    @NotNull
    @Contract("null -> new")
    public static Integer[] box(int[] primitiveArray) {
        if (primitiveArray == null) {
            return new Integer[0];
        }

        return Arrays
                .stream(primitiveArray)   // IntStream
                .boxed()                  // 装箱成 Stream<Integer>
                .toArray(Integer[]::new);
    }

    @NotNull
    public static Long[] box(long[] primitiveArray) {
        if (primitiveArray == null) {
            return new Long[0];
        }

        return Arrays
                .stream(primitiveArray)   // IntStream
                .boxed()                  // 装箱成 Stream<Long>
                .toArray(Long[]::new);
    }

    @NotNull
    public static Double[] box(double[] primitiveArray) {
        if (primitiveArray == null) {
            return new Double[0];
        }

        return Arrays
                .stream(primitiveArray)        // IntStream
                .boxed()                       // 装箱成 Stream<Double>
                .toArray(Double[]::new);
    }

    @NotNull
    public static int[] unbox(Integer[] referenceArray) {
        if (referenceArray == null) {
            return new int[0];
        }

        return Arrays
                .stream(referenceArray)        // Stream<Integer>
                .mapToInt(Integer::intValue)   // 拆箱成 IntStream
                .toArray();
    }

    @NotNull
    public static long[] unbox(Long[] referenceArray) {
        if (referenceArray == null) {
            return new long[0];
        }

        return Arrays
                .stream(referenceArray)       // Stream<Integer>
                .mapToLong(Long::longValue)   // 拆箱成 IntStream
                .toArray();
    }

    @NotNull
    public static double[] unbox(Double[] referenceArray) {
        if (referenceArray == null) {
            return new double[0];
        }

        return Arrays
                .stream(referenceArray)           // Stream<Integer>
                .mapToDouble(Double::doubleValue) // 拆箱成 IntStream
                .toArray();
    }

    /**
     * 获取数组指定索引处的值，如果索引越界，则返回默认值
     *
     * @param arr          数组
     * @param index        索引
     * @param <T>          数组元素类型
     * @param defaultValue 默认值
     * @return 数组指定索引处的值，如果索引越界，则返回默认值
     */
    public static <T> T get(T[] arr, int index, T defaultValue) {
        if (arr == null || index < 0 || index >= arr.length) {
            return defaultValue;
        }

        return arr[index];
    }

    /**
     * 获取数组指定索引处的值，如果索引越界，则返回默认值
     *
     * @param arr   数组
     * @param index 索引
     * @param <T>   数组元素类型
     * @return 数组指定索引处的值，如果索引越界，则返回默认值
     */
    public static <T> T get(T[] arr, int index) {
        if (arr == null) {
            return null;
        }

        // noinspection all //调用的时候，开发人员会自己保证类型正确
        var defaultValue = (T) ObjectHelper.getDefaultValue(arr.getClass().getComponentType());
        return get(arr, index, defaultValue);
    }

}
