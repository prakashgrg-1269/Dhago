package com.clothingstore.model;

/**
 * Category model represents a product category with gender target and description.
 */
public class Category {
    private int categoryId;
    private String name;
    private String gender;
    private String description;

    public Category() {}

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
