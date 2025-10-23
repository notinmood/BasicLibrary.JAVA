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
    public static final String GB2312_NAME = "GB2312";
    public static final String GBK_NAME = "GBK";
    public static final String UTF_8_NAME = "UTF-8";

    public static final Charset GB2312 = getGB2312();
    public static final Charset GBK = getGBK();
    public static final Charset UTF_8 = getUTF8();
    public static final Charset UTF8 = getUTF8();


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
        return getCharset(GB2312_NAME);
    }

    /**
     * 获取GBK字符集
     *
     * @return GBK字符集
     */
    public static Charset getGBK() {
        return getCharset(GBK_NAME);
    }

    /**
     * 获取UTF-8的字符集
     * （跟getUTF_8互为别名）
     *
     * @return UTF-8字符集
     */
    public static Charset getUTF8() {
        return StandardCharsets.UTF_8;
    }

    /**
     * 获取UTF-8的字符集
     * （跟getUTF8互为别名）
     *
     * @return UTF-8字符集
     */
    @SuppressWarnings("all")
    public static Charset getUTF_8() {
        return getUTF8();
    }

}
