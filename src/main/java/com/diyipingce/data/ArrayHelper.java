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
import java.util.*;

public class ArrayHelper {
    private ArrayHelper() {
    }

    public static boolean isArray(Object obj) {
        return obj != null && obj.getClass().isArray();
    }

    /**
     * 将数组转成列表list
     *
     * @param arr 待转换的数组
     * @param <T> 数组元素类型
     * @return 转换后的列表(如果传入的是基本类型的数组（比如int[]），则返回的是包装类型的列表（比如List<Integer>）)
     */
    @NotNull
    public static <T> List<T> toList(Object[] arr) {
        if (arr == null || arr.length == 0) {
            return Collections.emptyList();
        }

        // noinspection all
        return (List<T>) Arrays.asList(arr);
    }

    @NotNull
    @Contract(pure = true)

    public static <T> T[] fromList(@NotNull List<T> list, Class<T> clazz) {
        // noinspection all
        T[] targetArray = (T[]) Array.newInstance(clazz, list.size());
        return list.toArray(targetArray);
    }

    /**
     * 将数组转换为字符串，并用指定分隔符连接
     *
     * @param arr       待转换的数组
     * @param delimiter 分隔符
     * @return 转换后的字符串
     */
    @NotNull
    public static String implode(Object[] arr, String delimiter) {
        if (arr == null) {
            return "";
        }

        if (!isArray(arr)) {
            return "";
        }

        if (delimiter == null) {
            delimiter = "";
        }


        int length = Array.getLength(arr);
        if (length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(Array.get(arr, i));
            sb.append(delimiter);
        }


        if (sb.isEmpty()) {
            return "";
        }

        sb.setLength(sb.length() - delimiter.length());
        return sb.toString();
    }
}
