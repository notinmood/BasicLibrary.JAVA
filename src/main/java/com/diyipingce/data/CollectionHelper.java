/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : CollectionHelper.java
 * @time     : 10:07:07
 * @date     : 2025/10/10
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import java.util.Collection;

public class CollectionHelper {
    private CollectionHelper() {
    }

    /**
     * 判断给定的集合是否为空（isEmpty的别名）
     *
     * @param collection 待判断的集合
     * @param <T>        集合中元素的类型
     * @return true 集合为空，false 集合不为空
     */
    public static <T> boolean empty(Collection<T> collection) {
        return isEmpty(collection);
    }

    /**
     * 判断给定的集合是否为空
     *
     * @param collection 待判断的集合
     * @param <T>        集合中元素的类型
     * @return true 集合为空，false 集合不为空
     */
    public static <T> boolean isEmpty(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    /**
     * 判断给定的集合是否为非空
     *
     * @param collection 待判断的集合
     * @param <T>        集合中元素的类型
     * @return true 集合为非空，false 集合为空
     */
    public static <T> boolean isNotEmpty(Collection<T> collection) {
        return !isEmpty(collection);
    }
}


