package warehouse.utils;

public class CategoryValidator{
    public static boolean isValidCategoryName(String name) {
        if (name == null) {
            return false;
        }
        if (name.length() < 2 || name.length() > 50) {
            return false;
        }
        String pattern = "^[a-zA-Zа-яА-Я\\s\\-]+$";
        return name.matches(pattern);
    }
}