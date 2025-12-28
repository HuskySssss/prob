package warehouse.model;

import warehouse.utils.CategoryValidator;

public class Category{
    int id;
    String name;
    String description;

    public Category(int id, String name, String description){  
        if (!CategoryValidator.isValidCategoryName(name)){
            throw new IllegalArgumentException("Invalid category name: " + name);
        }
        this.description = description;
        this.id = id;
        this.name = name;

    }

    private void setId(int id){
        this.id = id;
    }
    private void setDescription(String description){
        this.description = description;
    }
    private void setName(String name){
        this.name = name;
    }
    private int getId(){
        return id;
    }
    private String getName(){
        return name;
    }
    private String getDescription(){
        return description;
    }

     @Override
    public String toString() {
        return String.format("Category[id=%d, name='%s', description='%s']", 
                id, name, description);
    }
}