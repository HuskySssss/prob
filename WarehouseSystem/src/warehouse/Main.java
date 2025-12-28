package warehouse;

import warehouse.model.*;
import warehouse.utils.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Шаг 2: Работа со строками и валидация ===\n");
        
        // Демонстрация валидации имени товара
        System.out.println("Product Name Validation:");
        String[] testNames = {"Laptop Pro 15", "L", "Product@123", "", null};
        for (String name : testNames){
            boolean isValid = ProductValidator.isValidProductName(name);
            System.out.println("\"" + name + "\" is valid: " + isValid);
        }
        // Демонстрация форматирования цен
        System.out.println("\nPrice Formatting:");
        double[] testPrices = {45000.0, 1200.0, 500.0, 1234567.89};
        for (double price : testPrices) {
            System.out.println(price + " - \"" + PriceFormatter.formatPrice(price) + "\"");
        }
        // Демонстрация форматирования количества
        System.out.println("\nQuantity Formatting:");
        System.out.println("(100, PIECE) - \"" + QuantityFormatter.formatQuantity(100, Unit.PIECE) + "\"");
        System.out.println("(50, KILOGRAM) - \"" + QuantityFormatter.formatQuantity(50, Unit.KILOGRAM) + "\"");
        System.out.println("(25, BOX) - \"" + QuantityFormatter.formatQuantity(25, Unit.BOX) + "\"");
        // Демонстрация проверки статуса запаса
        System.out.println("\nStock Status Check:");
        System.out.println("Quantity: 15, Min: 3 - \"" + QuantityFormatter.isLowStock(15, 3));
        System.out.println("Quantity: 2, Min: 5 - \"" + QuantityFormatter.isLowStock(2, 5));
        System.out.println("Quantity: 0, Min: 10 - \"" + QuantityFormatter.isLowStock(0, 10));

        System.out.println("\nTotal Price Calculation:");
        System.out.println("10 units × 500.00 = " + PriceFormatter.calculateTotal(10, 500.00));

        System.out.println("\nCategory Name Validation:");
        String[] nameCategory = {"Electronics", "E", "Category@123"};
        for(String name : nameCategory){
            boolean isValid = CategoryValidator.isValidCategoryName(name);
            System.out.println("\"" + name + "\" is valid: " + isValid);
        }

        System.out.println("\nText Normalization:");
        System.out.println("Raw:  hello  world  ");
        System.out.println("Normalized: " + StringNormalizer.normalize("  hello  world  "));
    }
}