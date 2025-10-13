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

import java.util.Collection;

public class ObjectHelper {
    private ObjectHelper() {
    }

    //public static boolean isEmpty(Object obj) {
    //    return empty(obj);
    //}
    //
    //public static boolean notEmpty(Object obj) {
    //    return !empty(obj);
    //}

    public static <T> boolean empty(T obj) {
        // noinspection all
        if (obj == null) {
            return true;
        }

        if (obj instanceof String s) {
            return s.isEmpty();
        }

        if (obj instanceof Collection) {
            return ((Collection<?>) obj).isEmpty();
        }
        //if (files == null || files.length == 0) {
        //    System.out.println("当前目录下没有文件或目录");
        //    return;
        //}

        return false;
    }

    //public static boolean empty(Object obj) {
    //    if (obj == null) {
    //        return true;
    //    }
    //
    //    if (obj instanceof String s) {
    //        return s.isEmpty();
    //    }
    //
    //    return false;
    //}


}
