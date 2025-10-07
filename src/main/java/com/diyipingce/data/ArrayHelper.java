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

import java.util.List;

public class ArrayHelper {
    private ArrayHelper() {
    }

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
}
