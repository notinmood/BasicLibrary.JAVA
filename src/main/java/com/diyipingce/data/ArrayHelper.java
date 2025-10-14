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

import java.util.List;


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
}
