/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : CharsetHelperTest.java
 * @time     : 14:26:24
 * @date     : 2025/10/23
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: Less is more. Simple is best!
 */

package com.diyipingce.data;
import org.junit.Test;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;

public class CharsetHelperTest {

    @Test
    public void testGetCharset() {
        // 测试获取UTF-8字符集
        Charset utf8Charset = CharsetHelper.getCharset("UTF-8");
        assertEquals(StandardCharsets.UTF_8, utf8Charset);

        // 测试获取GBK字符集
        Charset gbkCharset = CharsetHelper.getCharset("gbk");
        assertEquals(Charset.forName("GBK"), gbkCharset);

        // 测试获取ISO-8859-1字符集
        Charset iso88591Charset = CharsetHelper.getCharset("ISO-8859-1");
        assertEquals(StandardCharsets.ISO_8859_1, iso88591Charset);

        // 测试获取不存在的字符集，应返回UTF-8
        Charset nonExistentCharset = CharsetHelper.getCharset("NonExistentCharset");
        assertEquals(StandardCharsets.UTF_8, nonExistentCharset);
    }

    @Test
    public void testGetGB2312() {
        // 测试获取GB2312字符集
        Charset gb2312Charset = CharsetHelper.getGB2312();
        assertEquals("GB2312", gb2312Charset.name());
    }

    @Test
    public void testGetGBK() {
        // 测试获取GBK字符集
        Charset gbkCharset = CharsetHelper.getGBK();
        assertEquals("GBK", gbkCharset.name());
    }
}
