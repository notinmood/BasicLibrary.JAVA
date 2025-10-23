package com.diyipingce.data;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

/**
 * 字符串处理工具类
 */
public class StringHelper {
    private StringHelper() {
    }

    /**
     * 反转字符串
     *
     * @param content 待反转的字符串
     * @return 反转后的字符串
     */
    public static String reverseString(String content) {
        if (content == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = content.length() - 1; i >= 0; i--) {
            sb.append(content.charAt(i));
        }
        return sb.toString();
    }

    /**
     * 合并数组的元素为字符串
     *
     * @param arr       待合并的数组
     * @param delimiter 分隔符
     * @return 合并后的字符串
     */
    public static String implode(String[] arr, String delimiter) {
        if (arr == null) {
            return null;
        }

        if (delimiter == null) {
            delimiter = "";
        }

        return String.join(delimiter, arr);
    }

    /**
     * 分割字符串为数组
     *
     * @param content   待分割的字符串
     * @param delimiter 分隔符
     * @return 分割后的数组
     */
    @NotNull
    @Contract(value = "null, _ -> new; !null, null -> new", pure = true)
    public static String[] explode(String content, String delimiter) {
        if (content == null) {
            return new String[0];
        }
        if (delimiter == null) {
            return new String[]{content};
        }
        return content.split(delimiter);
    }

    /**
     * 将字符串的第一个字母转为小写
     *
     * @param content 待处理的字符串
     * @return 返回首字母小写的字符串
     */
    public static String lowerCaseFirstLetter(String content) {
        if (content == null || content.isEmpty()) return content;
        char[] val = content.toCharArray();
        val[0] = Character.toLowerCase(val[0]);
        return new String(val);
    }

    /**
     * 将字符串的第一个字母转为大写
     *
     * @param content 待处理的字符串
     * @return 返回首字母大写的字符串
     */
    public static String upperCaseFirstLetter(String content) {
        if (content == null || content.isEmpty()) return content;
        char[] val = content.toCharArray();
        val[0] = Character.toUpperCase(val[0]);
        return new String(val);
    }

    /**
     * 判断字符串是否以指定字符串结尾
     *
     * @param content 全量字符串
     * @param ends    结尾字符串
     * @return 是否以指定字符串结尾
     */
    public static boolean isEndsWith(String content, String... ends) {
        if (content == null || ends == null) {
            return false;
        }

        if (ends.length == 0) {
            return true;
        }

        for (String end : ends) {
            if (content.endsWith(end)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断字符串是否以指定字符串开头
     *
     * @param content 全量字符串
     * @param starts  开头字符串
     * @return 是否以指定字符串开头
     */
    public static boolean isStartsWith(String content, String... starts) {
        if (content == null || starts == null) {
            return false;
        }

        if (starts.length == 0) {
            return true;
        }

        for (String start : starts) {
            if (content.startsWith(start)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断字符串是否包含指定字符串
     *
     * @param content 待判断的字符串
     * @param subs    指定字符串
     * @return 是否包含指定字符串
     */
    public static boolean isContains(String content, String... subs) {
        if (content == null || subs == null) {
            return false;
        }
        for (String sub : subs) {
            if (content.contains(sub)) {
                return true;
            }
        }

        return false;
    }

    /**
     * 判断字符串是否相等(默认大小写敏感)
     *
     * @param value1 字符串1
     * @param value2 字符串2
     * @return true: 字符串相等; false: 字符串不相等
     */
    public static boolean equals(String value1, String value2) {
        return equals(value1, value2, false);
    }

    /**
     * 判断字符串是否相等
     *
     * @param value1     字符串1
     * @param value2     字符串2
     * @param ignoreCase 是否忽略大小写
     * @return true: 字符串相等; false: 字符串不相等
     */
    public static boolean equals(String value1, String value2, boolean ignoreCase) {
        if (ignoreCase && value1 != null && value2 != null) {
            value1 = value1.toLowerCase();
            value2 = value2.toLowerCase();
        }

        return Objects.equals(value1, value2);
    }

    /**
     * 判断字符串是否相等(忽略大小写)
     *
     * @param value1 字符串1
     * @param value2 字符串2
     * @return true: 字符串相等; false: 字符串不相等
     */
    public static boolean equalsIgnoreCase(String value1, String value2) {
        return equals(value1, value2, true);
    }

    /**
     * 判断字符串是否包含指定字符串(isContains的别名)
     *
     * @param content 待判断的字符串
     * @param subs    指定字符串
     * @return 是否包含指定字符串
     */
    public static boolean contains(String content, String... subs) {
        return isContains(content, subs);
    }

    /**
     * 将字符串转换为整数
     *
     * @param value 待转换的字符串
     * @return 返回转换后的整数
     */
    public static int toInt(String value) {
        if (value == null) {
            return 0;
        }

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 将字符串转换为长整数
     *
     * @param value 待转换的字符串
     * @return 返回转换后的长整数
     */
    public static double toDouble(String value) {
        if (value == null) {
            return 0.0;
        }

        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * 将数字转换为字符串
     *
     * @param value 待转换的数字
     * @return 转换后的字符串
     */
    @NotNull
    @Contract(pure = true)
    public static String fromNumber(double value) {
        return String.valueOf(value);
    }

    /**
     * 在 content 前面补 padChar，直到总长度 = wholeLength
     * 如果 content 本身已超长，直接返回original。
     *
     * @param content     待补充的字符串
     * @param padChar     补充的字符
     * @param wholeLength 补充后的总长度
     * @return 补充后的字符串
     */
    @NotNull
    public static String padBefore(String content, char padChar, int wholeLength) {
        return pad(content, padChar, wholeLength, true);
    }

    /**
     * 在 content 后面补 padChar，直到总长度 = wholeLength
     * 如果 content 本身已超长，直接返回original。
     *
     * @param content     待补充的字符串
     * @param padChar     补充的字符
     * @param wholeLength 补充后的总长度
     * @return 补充后的字符串
     */
    @NotNull
    public static String padAfter(String content, char padChar, int wholeLength) {
        return pad(content, padChar, wholeLength, false);
    }

    @NotNull
    private static String pad(String content, char padChar, int wholeLength, boolean isBefore) {
        if (content == null) content = ""; // 空指针保护
        int need = wholeLength - content.length();

        //if (need <= 0) return content.substring(-need); // 超长截断
        if (need <= 0) return content; // 超长, 直接返回

        if (isBefore) {
            return String.valueOf(padChar).repeat(need) + content;
        }

        return content + String.valueOf(padChar).repeat(need);
    }

    /**
     * 判断字符串是否为空(null)或空白字符串
     *
     * @param str 待判断的字符串
     * @return 是否为空或空白字符串
     */
    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * 判断字符串是否为空(null)或空白字符串(空格、制表符、换行符等)
     *
     * @param str 待判断的字符串
     * @return true: 为空或空白字符串; false: 非空白字符串
     */
    public static boolean isBlank(String str) {
        return str == null || str.isBlank();
    }

    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    /**
     * 对带有占位符的字符串信息，进行格式化填充，形成完整的字符串。
     * 现在推荐直接使用 Java 系统自带的格式化方式,例如:"k的值为%s；v的值为%s"
     *
     * @param contentWithPlaceholder 带有占位符的字符串信息（占位符用{?}表示），例如 "I like this {?},do you known {?}"
     * @param realValueList          待填入的真实信息，用字符串数组表示，例如 ["qingdao","beijing"];
     * @return 格式化后的字符串
     */
    public static String format(String contentWithPlaceholder, String... realValueList) {
        String needle = "{?}";
        int p = contentWithPlaceholder.indexOf(needle);
        int i = 0;

        StringBuilder sb = new StringBuilder(contentWithPlaceholder);
        while (p != -1) {
            // 替换占位符
            String realValue = ArrayHelper.get(realValueList, i++, "");
            sb.replace(p, p + needle.length(), realValue);
            // 查找下一个占位符的位置
            p = sb.indexOf(needle, p + 1);
        }

        return sb.toString();
    }

    // 如果你需要处理 List<String> 类型的输入，可以添加另一个重载方法
    public static String format(String stringData, List<String> realValueList) {
        return format(stringData, realValueList.toArray(new String[0]));
    }


}
