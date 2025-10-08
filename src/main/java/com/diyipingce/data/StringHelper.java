package com.diyipingce.data;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class StringHelper {
    private StringHelper() {
    }

    public static String reverseString(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static String implode(String[] arr, String delimiter) {
        if (arr == null) {
            return null;
        }

        if (delimiter == null) {
            delimiter = "";
        }

        return String.join(delimiter, arr);
    }

    @NotNull
    @Contract(value = "null, _ -> new; !null, null -> new", pure = true)
    public static String[] explode(String original, String delimiter) {
        if (original == null) {
            return new String[0];
        }
        if (delimiter == null) {
            return new String[]{original};
        }
        return original.split(delimiter);
    }

    /**
     * 将字符串的第一个字母转为小写
     * @param value 待处理的字符串
     * @return 返回首字母小写的字符串
     */
    public static String lowerCaseFirstLetter(String value) {
        if (value == null || value.isEmpty()) return value;
        char[] val = value.toCharArray();
        val[0] = Character.toLowerCase(val[0]);
        return new String(val);
    }

    /**
     * 将字符串的第一个字母转为大写
     * @param value 待处理的字符串
     * @return 返回首字母大写的字符串
     */
    public static String upperCaseFirstLetter(String value) {
        if (value == null || value.isEmpty()) return value;
        char[] val = value.toCharArray();
        val[0] = Character.toUpperCase(val[0]);
        return new String(val);
    }
}
