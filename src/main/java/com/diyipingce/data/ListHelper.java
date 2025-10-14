/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : ListHelper.java
 * @time     : 17:15:19
 * @date     : 2025/10/11
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListHelper {
    /**
     * 将列表转换为字符串，并用指定分隔符连接
     *
     * @param arr       待转换的数组
     * @param delimiter 分隔符
     * @param <T>       数组元素类型
     * @return 转换后的字符串
     */
    public static <T> String implode(List<T> arr, String delimiter) {
        if (arr == null || arr.isEmpty()) {
            return null;
        }

        if (delimiter == null) {
            delimiter = "";
        }

        StringBuilder sb = new StringBuilder();
        for (T element : arr) {
            sb.append(element).append(delimiter);
        }

        if (sb.isEmpty()) {
            return "";
        }

        sb.setLength(sb.length() - delimiter.length());
        return sb.toString();
    }

    /**
     * 将数组转成列表list
     *
     * @param arr 待转换的数组
     * @param <T> 数组元素类型
     * @return 转换后的列表
     */
    @NotNull
    public static <T> List<T> fromArray(T[] arr) {
        if (arr == null || arr.length == 0) {
            return Collections.emptyList();
        }

        return Arrays.asList(arr);
    }

    @NotNull
    @Contract(pure = true)
    public static <T> T[] toArray(@NotNull List<T> list, Class<T> clazz) {
        // noinspection all
        T[] targetArray = (T[]) Array.newInstance(clazz, list.size());
        return list.toArray(targetArray);
    }
}
