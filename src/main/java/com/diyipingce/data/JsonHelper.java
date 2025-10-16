/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : JSONHelper.java
 * @time     : 08:25:48
 * @date     : 2025/10/16
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import com.alibaba.fastjson2.JSON;

/**
 * JSON工具类
 */
public class JsonHelper {
    private JsonHelper() {
    }

    /**
     * 将对象转换为JSON字符串
     *
     * @param obj 对象
     * @return JSON字符串
     */
    public static String toJson(Object obj) {
        return JSON.toJSONString(obj);
    }

    /**
     * 将JSON字符串转换为对象
     *
     * @param json  JSON字符串
     * @param clazz 对象类型
     * @param <T>   对象类型
     * @return 目标对象
     */
    public static <T> T fromJson(String json, Class<T> clazz) {
        return JSON.parseObject(json, clazz);
    }
}
