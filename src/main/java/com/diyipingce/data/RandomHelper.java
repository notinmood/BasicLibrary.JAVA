/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : RandomHelper.java
 * @time     : 09:35:53
 * @date     : 2025/10/19
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public class RandomHelper {
    public static final Random random = new Random();

    private RandomHelper() {
    }

    public static int getInt(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    public static int getInt(int max) {
        return getInt(1, max);
    }

    public static int getInt() {
        return getInt(1, Integer.MAX_VALUE);
    }

    public static double getDouble(double min, double max) {
        return min + (max - min) * random.nextDouble();
    }

    public static double getDouble(double max) {
        return getDouble(0, max);
    }

    public static double getDouble() {
        return getDouble(0, Double.MAX_VALUE);
    }

    /**
     * 随机获取0到1之间的小数部分
     *
     * @return 随机小数部分
     */
    public static double getFractionalPart() {
        return random.nextDouble();
    }

    /**
     * 随机获取数组中的元素
     *
     * @param arr 原始数组
     * @param <T> 数组中元素的数据类型
     * @return 数组中的随机元素
     */
    public static <T> T getElement(T[] arr) {
        Optional<T[]> optional = Optional.ofNullable(arr);
        return optional.map(a -> a[random.nextInt(a.length)]).orElse(null);
    }

    /**
     * 随机获取list中的元素
     *
     * @param list 原始list
     * @param <T>  list中元素的数据类型
     * @return list中的随机元素
     */
    public static <T> T getElement(List<T> list) {
        Optional<List<T>> optional = Optional.ofNullable(list);
        return optional.map(l -> l.get(random.nextInt(l.size()))).orElse(null);
    }
}
