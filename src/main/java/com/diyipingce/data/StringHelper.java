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
}
