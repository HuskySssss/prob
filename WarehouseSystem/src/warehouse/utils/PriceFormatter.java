package warehouse.utils;

import java.text.DecimalFormat;

public class PriceFormatter{
    public static String formatPrice(double price){
        DecimalFormat formatter = new DecimalFormat("#,##0.00 ₽");
        return formatter.format(price);
    }
    public static String formatPriceSimple(double price){
        DecimalFormat formatter = new DecimalFormat("0.00");
        return formatter.format(price);
    }
    public static double calculateTotal(int quantity, double pricePerUnit){
        return quantity * pricePerUnit;
    }
}