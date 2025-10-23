/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : CharsetHelper.java
 * @time     : 11:47:04
 * @date     : 2025/10/23
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;


import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.SortedMap;
import java.util.stream.Stream;

public class CharsetHelper {
    //定义一个常量
    public static final String GB2312 = "GB2312";
    public static final String GBK = "GBK";
    public static final String UTF_8 = "UTF-8";
    public static final String UTF_16 = "UTF-16";
    public static final String ISO_8859_1 = "ISO-8859-1";

    private CharsetHelper() {
    }

    /**
     * 根据给定的名称获取字符集
     *
     * @param charsetName 字符集的名称
     * @return 目标字符集
     */
    public static Charset getCharset(String charsetName) {
        SortedMap<String, Charset> stringCharsetSortedMap = Charset.availableCharsets();
        Stream<Map.Entry<String, Charset>> stream = stringCharsetSortedMap.entrySet().stream();
        return stream.filter(entry -> entry.getValue().name().equalsIgnoreCase(charsetName))
                .findFirst()
                .map(Map.Entry::getValue)
                .orElse(StandardCharsets.UTF_8);
    }

    /**
     * 获取GB2312字符集
     *
     * @return GB2312字符集
     */
    public static Charset getGB2312() {
        return getCharset(GB2312);
    }

    /**
     * 获取GBK字符集
     *
     * @return GBK字符集
     */
    public static Charset getGBK() {
        return getCharset(GBK);
    }

}
