package warehouse.service;

import warehouse.model.Category;
import warehouse.model.Product;
import warehouse.service.WarehouseService;
import warehouse.utils.PriceFormatter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryStatistics {
    
    public static int getTotalProducts(WarehouseService service) {
        return service.getTotalProducts();
    }
    
    public static int getTotalCategories(WarehouseService service) {
        return service.getTotalCategories();
    }
    
    public static int getLowStockProductCount(WarehouseService service) {
        return service.getLowStockProducts().size();
    }
    
    public static List<Product> getLowStockProducts(WarehouseService service) {
        return service.getLowStockProducts();
    }
    
    public static Product getMostExpensiveProduct(WarehouseService service) {
        List<Product> products = service.getAllProducts();
        if (products.isEmpty()) {
            return null;
        }
        
        Product mostExpensive = products.get(0);
        for (Product product : products) {
            if (product.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = product;
            }
        }
        return mostExpensive;
    }
    
    public static Product getCheapestProduct(WarehouseService service) {
        List<Product> products = service.getAllProducts();
        if (products.isEmpty()) {
            return null;
        }
        
        Product cheapest = products.get(0);
        for (Product product : products) {
            if (product.getPrice() < cheapest.getPrice()) {
                cheapest = product;
            }
        }
        return cheapest;
    }
    
    public static double getTotalInventoryValue(WarehouseService service) {
        double total = 0.0;
        for (Product product : service.getAllProducts()) {
            total += product.getQuantity() * product.getPrice();
        }
        return total;
    }
    
    public static Map<Integer, Integer> getProductCountByCategory(WarehouseService service) {
        Map<Integer, Integer> countMap = new HashMap<>();
        
        for (Product product : service.getAllProducts()) {
            int categoryId = product.getCategoryId();
            countMap.put(categoryId, countMap.getOrDefault(categoryId, 0) + 1);
        }
        
        return countMap;
    }
    
    public static Category getCategoryWithMostProducts(WarehouseService service) {
        Map<Integer, Integer> countMap = getProductCountByCategory(service);
        
        if (countMap.isEmpty()) {
            return null;
        }
        
        int maxCategoryId = -1;
        int maxCount = -1;
        
        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxCategoryId = entry.getKey();
            }
        }
        
        return service.getCategory(maxCategoryId);
    }
}