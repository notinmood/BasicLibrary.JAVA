/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : RegexHelper.java
 * @time     : 10:09:24
 * @date     : 2025/10/16
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexHelper {
    private RegexHelper() {
    }

    /**
     * 判断整个字符串整体上是否匹配正则表达式
     *
     * @param content 待匹配的字符串
     * @param regex   待匹配的正则表达式
     * @return true:匹配成功 false:匹配失败
     */
    @Contract(pure = true)
    public static boolean isWholeMatched(String content, String regex) {
        if (content == null || regex == null) {
            return false;
        }

        return content.matches(regex);
    }

    /**
     * 判断字符串是否包含正则表达式表达的子字符串
     *
     * @param content 待匹配的字符串
     * @param regex   待匹配的正则表达式
     * @return true:包含子串 false:不包含子串
     */
    public static boolean isContains(String content, String regex) {
        if (content == null || regex == null) {
            return false;
        }

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(content);

        return matcher.find();
    }

    /**
     * 判断字符串是否包含正则表达式表达的子字符串
     * (isContains的别名)
     *
     * @param content 待匹配的字符串
     * @param regex   待匹配的正则表达式
     * @return true:包含子串 false:不包含子串
     */
    public static boolean contains(String content, String regex) {
        return isContains(content, regex);
    }

    /**
     * 从 content 中提取所有符合 regex 的子串，并通过列表的形式返回
     *
     * @param content 源字符串
     * @param regex   正则表达式（可含分组）
     * @return 匹配到的子串列表
     */
    @NotNull
    public static List<String> getMatchedSubItems(String content, String regex) {
        if (content == null || regex == null) {
            return Collections.emptyList();
        }

        List<String> result = new ArrayList<>();

        Matcher m = Pattern.compile(regex).matcher(content);
        while (m.find()) {
            // group(0) 代表整个匹配
            result.add(m.group());
        }
        return result;
    }

    /**
     * 从 content 中替换所有符合 regex 的子串，并返回替换后的字符串
     *
     * @param content     源字符串
     * @param regex       正则表达式（可含分组）
     * @param replacement 要替换的新字符串
     * @return 替换后的字符串
     */
    @Contract(pure = true)
    public static String replace(String content, String regex, String replacement) {
        if (content == null || regex == null || replacement == null) {
            return content;
        }

        //Pattern pattern = Pattern.compile(regex);
        //Matcher matcher = pattern.matcher(content);
        //return matcher.replaceAll(replacement);
        return content.replaceAll(regex, replacement);
    }
}
