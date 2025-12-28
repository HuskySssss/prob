package warehouse.utils;

public class StringNormalizer{
    public static String normalize(String text) {
        if (text == null) {
            return "";
        }
        String normalized = text.trim();
        normalized = normalized.replaceAll("\\s+", " ");
        return normalized;
    }
}