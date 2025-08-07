package org.example.model;

import java.io.Serializable;

public class Category implements Serializable {
    int categoryId;
    String category;

    // no-arg constructor
    public Category() {
    }

    public Category(int categoryId, String category) {
        this.categoryId = categoryId;
        this.category = category;
    }


    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Category{" +
                "categoryId=" + categoryId +
                ", category='" + category + '\'' +
                '}';
    }
}
