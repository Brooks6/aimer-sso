/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 14:20
 */
package com.aimer.boot.utils;

import java.util.Collection;

/**
 * StringUtils 工具类
 * 提供常见的字符串处理方法
 */
public class StringUtils {

    /**
     * 判断字符串是否为空
     *
     * @param str 要检查的字符串
     * @return 如果字符串为 null 或长度为 0，则返回 true
     */
    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    /**
     * 判断字符串是否为空白
     *
     * @param str 要检查的字符串
     * @return 如果字符串为 null、空字符串或仅包含空白字符，则返回 true
     */
    public static boolean isBlank(String str) {
        int strLen;
        if (str == null || (strLen = str.length()) == 0) {
            return true;
        }
        for (int i = 0; i < strLen; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 去除字符串前后的空格
     *
     * @param str 要处理的字符串
     * @return 去除前后空格后的字符串，如果输入为 null 则返回 null
     */
    public static String trim(String str) {
        return str == null ? null : str.trim();
    }

    /**
     * 去除字符串的所有空格
     *
     * @param str 要处理的字符串
     * @return 去除所有空格后的字符串，如果输入为 null 则返回 null
     */
    public static String trimAllWhitespace(String str) {
        if (isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!Character.isWhitespace(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 使用指定的分隔符连接字符串数组
     *
     * @param array 字符串数组
     * @param delimiter 分隔符
     * @return 连接后的字符串
     */
    public static String join(String[] array, String delimiter) {
        if (array == null || array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                sb.append(delimiter);
            }
            sb.append(array[i]);
        }
        return sb.toString();
    }

    /**
     * 使用指定的分隔符连接集合中的元素
     *
     * @param collection 集合
     * @param delimiter 分隔符
     * @return 连接后的字符串
     */
    public static String join(Collection<?> collection, String delimiter) {
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object item : collection) {
            if (!sb.isEmpty()) {
                sb.append(delimiter);
            }
            sb.append(item);
        }
        return sb.toString();
    }

    /**
     * 替换字符串中的所有目标子串
     *
     * @param text 原始字符串
     * @param searchString 目标子串
     * @param replacement 替换的子串
     * @return 替换后的字符串
     */
    public static String replace(String text, String searchString, String replacement) {
        if (isEmpty(text) || isEmpty(searchString) || replacement == null) {
            return text;
        }
        return text.replace(searchString, replacement);
    }

    /**
     * 替换字符串中的所有目标字符
     *
     * @param text 原始字符串
     * @param searchChar 目标字符
     * @param replacement 替换的字符
     * @return 替换后的字符串
     */
    public static String replace(String text, char searchChar, char replacement) {
        if (isEmpty(text)) {
            return text;
        }
        return text.replace(searchChar, replacement);
    }

    /**
     * 使用指定的分隔符拆分字符串
     *
     * @param str 要拆分的字符串
     * @param delimiter 分隔符
     * @return 拆分后的字符串数组
     */
    public static String[] split(String str, String delimiter) {
        if (isEmpty(str) || isEmpty(delimiter)) {
            return new String[0];
        }
        return str.split(delimiter);
    }

    /**
     * 拆分字符串，并移除空白
     *
     * @param str 要拆分的字符串
     * @param delimiter 分隔符
     * @return 拆分后并移除空白的字符串数组
     */
    public static String[] splitAndTrim(String str, String delimiter) {
        String[] result = split(str, delimiter);
        for (int i = 0; i < result.length; i++) {
            result[i] = trim(result[i]);
        }
        return result;
    }

    /**
     * 将字符串转换为大写
     *
     * @param str 要转换的字符串
     * @return 转换为大写的字符串
     */
    public static String toUpperCase(String str) {
        return str == null ? null : str.toUpperCase();
    }

    /**
     * 将字符串转换为小写
     *
     * @param str 要转换的字符串
     * @return 转换为小写的字符串
     */
    public static String toLowerCase(String str) {
        return str == null ? null : str.toLowerCase();
    }

    /**
     * 判断字符串是否包含子串
     *
     * @param str 原始字符串
     * @param searchString 要查找的子串
     * @return 如果包含则返回 true，否则返回 false
     */
    public static boolean contains(String str, String searchString) {
        return str != null && searchString != null && str.contains(searchString);
    }

    /**
     * 判断字符串是否以指定前缀开始
     *
     * @param str 原始字符串
     * @param prefix 前缀
     * @return 如果是指定前缀开始则返回 true，否则返回 false
     */
    public static boolean startsWith(String str, String prefix) {
        return str != null && prefix != null && str.startsWith(prefix);
    }

    /**
     * 判断字符串是否以指定后缀结束
     *
     * @param str 原始字符串
     * @param suffix 后缀
     * @return 如果是指定后缀结束则返回 true，否则返回 false
     */
    public static boolean endsWith(String str, String suffix) {
        return str != null && suffix != null && str.endsWith(suffix);
    }
}
