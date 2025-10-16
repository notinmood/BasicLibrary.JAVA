package com.diyipingce.data;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RegexHelperTest {

    // 测试 isWholeMatched 的正常情况
    @Test
    void testIsWholeMatched_HappyPath() {
        assertTrue(RegexHelper.isWholeMatched("12345", "\\d+"));
        assertFalse(RegexHelper.isWholeMatched("abc123", "\\d+"));
    }

    // 测试 isWholeMatched 的边界情况：传入的字符串或正则表达式为 null
    @Test
    void testIsWholeMatched_EdgeCases() {
        assertFalse(RegexHelper.isWholeMatched(null, "\\d+"));
        assertFalse(RegexHelper.isWholeMatched("12345", null));
        assertFalse(RegexHelper.isWholeMatched(null, null));
    }

    // 测试 isContains 的正常情况
    @Test
    void testIsContains_HappyPath() {
        assertTrue(RegexHelper.isContains("abc123", "\\d+"));
        assertFalse(RegexHelper.isContains("abcdef", "\\d+"));
    }

    // 测试 isContains 的边界情况：传入的字符串或正则表达式为 null
    @Test
    void testIsContains_EdgeCases() {
        assertFalse(RegexHelper.isContains(null, "\\d+"));
        assertFalse(RegexHelper.isContains("abc123", null));
        assertFalse(RegexHelper.isContains(null, null));
    }

    // 测试 contains 的正常情况
    @Test
    void testContains_HappyPath() {
        assertTrue(RegexHelper.contains("abc123", "\\d+"));
        assertFalse(RegexHelper.contains("abcdef", "\\d+"));
    }

    // 测试 contains 的边界情况：传入的字符串或正则表达式为 null
    @Test
    void testContains_EdgeCases() {
        assertFalse(RegexHelper.contains(null, "\\d+"));
        assertFalse(RegexHelper.contains("abc123", null));
        assertFalse(RegexHelper.contains(null, null));
    }

    // 测试 getMatchedSubItems 的正常情况
    @Test
    void testGetMatchedSubItems_HappyPath() {
        List<String> result = RegexHelper.getMatchedSubItems("abc123 def456", "\\d+");
        assertEquals(2, result.size());
        assertTrue(result.contains("123"));
        assertTrue(result.contains("456"));
    }

    // 测试 getMatchedSubItems 的边界情况：传入的字符串或正则表达式为 null
    @Test
    void testGetMatchedSubItems_EdgeCases() {
        assertEquals(Collections.emptyList(), RegexHelper.getMatchedSubItems(null, "\\d+"));
        assertEquals(0, RegexHelper.getMatchedSubItems("abc123", null).size());
    }

    // 测试 replace 的正常情况
    @Test
    void testReplace_HappyPath() {
        assertEquals("abc def", RegexHelper.replace("abc123 def456", "\\d+", ""));
        assertEquals("abc def", RegexHelper.replace("abc123 def456", "\\d+", ""));
    }

    // 测试 replace 的边界情况：传入的字符串或正则表达式或替换字符串为 null
    @Test
    void testReplace_EdgeCases() {
        assertNull(RegexHelper.replace(null, "\\d+", ""));
        assertEquals("abc123 def456", RegexHelper.replace("abc123 def456", null, ""));
        assertEquals("abc123 def456", RegexHelper.replace("abc123 def456", "\\d+", null));
    }
}
