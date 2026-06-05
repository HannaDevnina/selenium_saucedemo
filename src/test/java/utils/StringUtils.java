package utils;

public class StringUtils {

    public static String normalizeErrorString(String string) {
        return string.substring(string.indexOf(":") + 2);
    }
}
