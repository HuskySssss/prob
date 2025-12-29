package warehouse;

import java.util.List;
import java.util.Map;
import warehouse.model.Category;
import warehouse.model.Product;
import warehouse.model.Unit;
import warehouse.service.InventoryStatistics;
import warehouse.service.WarehouseService;
import warehouse.utils.PriceFormatter;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Шаг 3: Использование коллекций ===\n");
        
        // Создаем сервис склада
        WarehouseService warehouse = new WarehouseService();
        
        // Создаем категории
        System.out.println("Добавление категорий...");
        warehouse.addCategory(new Category(1, "Electronics", "Electronic devices and accessories"));
        warehouse.addCategory(new Category(2, "Clothing", "Apparel and footwear"));
        warehouse.addCategory(new Category(3, "Food", "Food and beverages"));
        warehouse.addCategory(new Category(4, "Office", "Office supplies"));
        warehouse.addCategory(new Category(5, "Books", "Books and magazines"));
        
        // Создаем товары
        System.out.println("Добавление товаров...\n");
        
        // Электроника (категория 1)
        warehouse.addProduct(new Product(1, "Laptop", 1, Unit.PIECE, 15, 3, 45000.0, "2025-01-10 08:00"));
        warehouse.addProduct(new Product(2, "Mouse", 1, Unit.PIECE, 100, 10, 800.0, "2025-01-10 09:00"));
        warehouse.addProduct(new Product(3, "Keyboard", 1, Unit.PIECE, 2, 5, 2500.0, "2025-01-11 10:00"));
        warehouse.addProduct(new Product(4, "Monitor", 1, Unit.PIECE, 8, 2, 12000.0, "2025-01-11 11:00"));
        warehouse.addProduct(new Product(5, "Headphones", 1, Unit.PIECE, 25, 5, 3500.0, "2025-01-12 14:00"));
        
        // Одежда (категория 2)
        warehouse.addProduct(new Product(6, "T-Shirt Blue", 2, Unit.PIECE, 80, 20, 1200.0, "2025-01-12 11:00"));
        warehouse.addProduct(new Product(7, "Polo Shirt", 2, Unit.PIECE, 45, 15, 1800.0, "2025-01-12 12:00"));
        warehouse.addProduct(new Product(8, "Jeans", 2, Unit.PIECE, 30, 10, 3000.0, "2025-01-13 09:00"));
        
        // Еда (категория 3)
        warehouse.addProduct(new Product(9, "Rice", 3, Unit.KILOGRAM, 3, 10, 100.0, "2025-01-13 08:30"));
        warehouse.addProduct(new Product(10, "Coffee", 3, Unit.KILOGRAM, 50, 5, 500.0, "2025-01-14 09:15"));
        warehouse.addProduct(new Product(11, "Sugar", 3, Unit.KILOGRAM, 15, 20, 80.0, "2025-01-14 10:00"));
        warehouse.addProduct(new Product(12, "Tea", 3, Unit.KILOGRAM, 40, 10, 300.0, "2025-01-14 11:00"));
        
        // Офисные принадлежности (категория 4)
        warehouse.addProduct(new Product(13, "Notebook", 4, Unit.PIECE, 150, 50, 150.0, "2025-01-15 08:00"));
        warehouse.addProduct(new Product(14, "Pen", 4, Unit.PIECE, 500, 100, 50.0, "2025-01-15 09:00"));
        warehouse.addProduct(new Product(15, "Paper A4", 4, Unit.BOX, 20, 5, 1200.0, "2025-01-15 10:00"));
        
        // Все категории
        System.out.println("=== Все категории (" + warehouse.getTotalCategories() + "): ===");
        for (Category category : warehouse.getAllCategories()) {
            System.out.println(category);
        }
        
        // Все товары
        System.out.println("\n=== Все товары (" + warehouse.getTotalProducts() + "): ===");
        for (Product product : warehouse.getAllProducts()) {
            System.out.println(product);
        }
        
        // Товары определенной категории
        System.out.println("\n=== Товары в категории 'Electronics' (ID=1): ===");
        List<Product> electronicsProducts = warehouse.getProductsByCategory(1);
        for (Product product : electronicsProducts) {
            System.out.println(product);
        }
        System.out.println("Всего: " + electronicsProducts.size() + " товаров");
        
        // Товары с низким запасом
        System.out.println("\n=== Товары с низким запасом: ===");
        List<Product> lowStockProducts = warehouse.getLowStockProducts();
        for (Product product : lowStockProducts) {
            System.out.println(product);
        }
        System.out.println("Всего: " + lowStockProducts.size() + " товаров с низким запасом");
        
        // Поиск товара по точному имени
        System.out.println("\n=== Поиск товара по имени 'Laptop': ===");
        Product foundProduct = warehouse.searchByName("Laptop");
        if (foundProduct != null) {
            System.out.println("Найден: " + foundProduct);
        } else {
            System.out.println("Товар не найден");
        }
        
        // Поиск товаров по ключевому слову
        System.out.println("\n=== Поиск товаров по ключевому слову 'shirt': ===");
        List<Product> shirts = warehouse.searchByKeyword("shirt");
        for (Product shirt : shirts) {
            System.out.println(shirt);
        }
        System.out.println("Найдено: " + shirts.size() + " товаров");
        
        // Статистика
        System.out.println("\n=== Статистика склада: ===");
        System.out.println("Всего товаров: " + InventoryStatistics.getTotalProducts(warehouse));
        System.out.println("Всего категорий: " + InventoryStatistics.getTotalCategories(warehouse));
        System.out.println("Товаров с низким запасом: " + InventoryStatistics.getLowStockProductCount(warehouse));
        
        Product mostExpensive = InventoryStatistics.getMostExpensiveProduct(warehouse);
        Product cheapest = InventoryStatistics.getCheapestProduct(warehouse);
        
        if (mostExpensive != null) {
            System.out.println("Самый дорогой товар: " + mostExpensive.getName() + 
                             " (" + PriceFormatter.formatPrice(mostExpensive.getPrice()) + ")");
        }
        
        if (cheapest != null) {
            System.out.println("Самый дешевый товар: " + cheapest.getName() + 
                             " (" + PriceFormatter.formatPrice(cheapest.getPrice()) + ")");
        }
        
        double totalValue = InventoryStatistics.getTotalInventoryValue(warehouse);
        System.out.println("Общая стоимость инвентаря: " + PriceFormatter.formatPrice(totalValue));
        
        // Распределение товаров по категориям
        System.out.println("\n=== Распределение товаров по категориям: ===");
        Map<Integer, Integer> productCountByCategory = InventoryStatistics.getProductCountByCategory(warehouse);
        for (Map.Entry<Integer, Integer> entry : productCountByCategory.entrySet()) {
            Category category = warehouse.getCategory(entry.getKey());
            if (category != null) {
                System.out.println(category.getName() + ": " + entry.getValue() + " товаров");
            }
        }
        
        // Категория с наибольшим количеством товаров
        Category categoryWithMostProducts = InventoryStatistics.getCategoryWithMostProducts(warehouse);
        if (categoryWithMostProducts != null) {
            int count = productCountByCategory.get(categoryWithMostProducts.getId());
            System.out.println("Категория с наибольшим количеством товаров: " + 
                             categoryWithMostProducts.getName() + " (" + count + " товаров)");
        }
        
        // Демонстрация операций со складом
        System.out.println("\n=== Демонстрация операций со складом: ===");
        
        // Получаем ноутбук
        Product laptop = warehouse.getProduct(1);
        if (laptop != null) {
            System.out.println("Исходное количество 'Laptop': " + laptop.getQuantity());
            
            // Добавляем на склад
            boolean added = warehouse.addStock(1, 10);
            if (added) {
                System.out.println("После добавления 10 единиц: " + laptop.getQuantity());
            }
            
            // Убираем со склада
            boolean removed = warehouse.removeStock(1, 8);
            if (removed) {
                System.out.println("После удаления 8 единиц: " + laptop.getQuantity());
            }
        }
        
        // Демонстрация удаления товара
        System.out.println("\n=== Демонстрация удаления товара: ===");
        System.out.println("Товаров до удаления: " + warehouse.getTotalProducts());
        
        boolean removed = warehouse.removeProduct(2); // Удаляем мышь
        if (removed) {
            System.out.println("Товар с ID=2 удален");
            System.out.println("Товаров после удаления: " + warehouse.getTotalProducts());
        }
        
        // Поиск удаленного товара
        Product deletedProduct = warehouse.getProduct(2);
        if (deletedProduct == null) {
            System.out.println("Товар с ID=2 не найден (удален)");
        }
        
        // Демонстрация удаления категории
        System.out.println("\n=== Демонстрация удаления категории: ===");
        System.out.println("Попытка удалить категорию с товарами (ID=1):");
        boolean categoryRemoved = warehouse.removeCategory(1);
        System.out.println("Удалена: " + categoryRemoved + " (ожидается false, так как в категории есть товары)");
        
        System.out.println("\nПопытка удалить пустую категорию (ID=5):");
        categoryRemoved = warehouse.removeCategory(5);
        System.out.println("Удалена: " + categoryRemoved + " (ожидается true, так как категория пустая)");
        
        System.out.println("\n=== Шаг 3 завершен ===");
    }
}