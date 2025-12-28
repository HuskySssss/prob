package warehouse.utils;

public class ProductValidator{
    public static boolean isValidProductName(String name){
        if (name == null){
            return false;
        }

        if(name.length() < 2 || name.length() > 100){
            return false;
        }
        String pattern = "^[a-zA-Zа-яА-Я0-9\\s\\-]+$";
        return name.matches(pattern);
    }
    public static boolean isValidQuantity(int quantity){
        return quantity >= 0 && quantity < 1000000;
    }
    public static boolean isValidPrice(double price){
        return price >= 0 && price < 10000000.0;
    }
    public static boolean isValidMinQuantity(int minQuantity){
        return minQuantity >= 0;
    }
}