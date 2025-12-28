package warehouse.utils;

import java.util.Stack;
import warehouse.model.Unit;

public class QuantityFormatter{
    public static String formatQuantity(int quantity, Unit unit){
        String unitStr = "";
        switch(unit){
            case PIECE:
                unitStr = "шт";
                break;
            case BOX:
                unitStr = "шт";
                break;
            case KILOGRAM:
                unitStr = "кг";
                break;
            case LITER:
                unitStr = "л";
                break;
            case METER:
                unitStr = "м";
                break;
        }
        return quantity + " " + unitStr;
    }
    public static boolean isLowStock(int quantity, int minQuantity){
        return quantity < minQuantity;
    }
    public static String getStockStatus(int quantity, int minQuantity) {
         if(quantity >= minQuantity){
            return "OK";
         }
         else{
            return "LOW STOCK";
         }
    }
}