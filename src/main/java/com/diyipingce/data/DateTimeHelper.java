/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : DateTimeHelper.java
 * @time     : 16:37:03
 * @date     : 2025/10/07
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.jetbrains.annotations.NotNull;

public class DateTimeHelper {
    private DateTimeHelper() {
    }

    @NotNull
    public static String getCurrentTime() {
        return java.time.LocalDateTime.now().toString();
    }
}
