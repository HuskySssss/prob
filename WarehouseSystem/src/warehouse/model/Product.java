package warehouse.model;

import warehouse.utils.ProductValidator;
import warehouse.utils.StringNormalizer;

public class Product{
    int id;
    String name;
    String addedAt;
    int categoryId;
    double price;
    Unit unit;
    int quantity;
    int minQuantity;

    public Product(int id, String name, int categoryId, Unit unit, int quantity, int minQuantity, double price, String addedAt){
        if(!ProductValidator.isValidProductName(name)){
            throw new IllegalArgumentException("Invalid product name: " + name);
        }
        if(!ProductValidator.isValidMinQuantity(minQuantity)){
            throw new IllegalArgumentException("Invalid quantity: " + quantity);
        }
        if (!ProductValidator.isValidPrice(price)) {
            throw new IllegalArgumentException("Invalid price: " + price);
        }
        if (!ProductValidator.isValidMinQuantity(minQuantity)) {
            throw new IllegalArgumentException("Invalid min quantity: " + minQuantity);
        }
        this.id = id;
        this.name = StringNormalizer.normalize(name);
        this.categoryId = categoryId;
        this.unit = unit;
        this.quantity = quantity;
        this.minQuantity = minQuantity;
        this.price = price;
        this.addedAt = addedAt;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public Unit getUnit() {
        return unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getMinQuantity() {
        return minQuantity;
    }

    public double getPrice() {
        return price;
    }

    public String getAddedAt() {
        return addedAt;
    }

    // Сеттеры
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setMinQuantity(int minQuantity) {
        this.minQuantity = minQuantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAddedAt(String addedAt) {
        this.addedAt = addedAt;
    }

    @Override
    public String toString() {
        return String.format(
            "Product[id=%d, name='%s', categoryId=%d, unit='%s', quantity=%d, " +
            "minQuantity=%d, price=%.1f, addedAt='%s']",
            id, name, categoryId, unit, quantity, minQuantity, price, addedAt
        );
    }
}