package warehouse.service;

import java.util.ArrayList;
import java.util.List;
import warehouse.model.Category;
import warehouse.model.Product;

public class WarehouseService{
    private List<Category> categories;
    private List<Product> products;

    public WarehouseService(){
        this.categories = new ArrayList<>();
        this.products = new ArrayList<>();
    }
    public void addCategory(Category category){
        categories.add(category);
    }
    public void addProduct(Product product){
        products.add(product);
    }
    public Category getCategory(int id){
        for(Category category : categories){
            if(category.getId() == id){
                return category;
            }
        }
        return null;
    }
    public Product getProduct(int id){
        for(Product product : products){
            if(product.getId() == id){
                return product;
            }
        }
        return null;
    }
    public List<Category> getAllCategories(){
        return new ArrayList<>(categories);
    }
    public List<Product> getAllProducts(){
        return new ArrayList<>(products);
    }
    public List<Product> getProductsByCategory(int categoryId){
        List<Product> result = new ArrayList<>();
        for(Product product : products){
            if(product.getCategoryId() == categoryId){
                result.add(product);
            }
        }
        return result;
    }
    public List<Product> getLowStockProducts() {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getQuantity() < product.getMinQuantity()) {
                result.add(product);
            }
        }
        return result;
    }
    public Product searchByName(String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }
    public List<Product> searchByKeyword(String keyword) {
        List<Product> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(lowerKeyword)) {
                result.add(product);
            }
        }
        return result;
    }
    public boolean removeProduct(int id) {
        return products.removeIf(product -> product.getId() == id);
    }
    public boolean removeCategory(int id) {
        // Проверяем, есть ли товары в этой категории
        for (Product product : products) {
            if (product.getCategoryId() == id) {
                return false; // Нельзя удалить категорию с товарами
            }
        }
        
        // Удаляем категорию
        return categories.removeIf(category -> category.getId() == id);
    }
    public boolean addStock(int productId, int quantity) {
        Product product = getProduct(productId);
        if (product != null && quantity > 0) {
            int newQuantity = product.getQuantity() + quantity;
            product.setQuantity(newQuantity);
            return true;
        }
        return false;
    }
    public boolean removeStock(int productId, int quantity) {
        Product product = getProduct(productId);
        if (product != null && quantity > 0 && product.getQuantity() >= quantity) {
            int newQuantity = product.getQuantity() - quantity;
            product.setQuantity(newQuantity);
            return true;
        }
        return false;
    }
    public int getTotalCategories() {
        return categories.size();
    }
    public int getTotalProducts() {
        return products.size();
    }
}