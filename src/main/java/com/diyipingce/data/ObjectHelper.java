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
        if (obj == null) {
            return true;
        }

        if (obj instanceof String s) {
            return s.isEmpty();
        }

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
