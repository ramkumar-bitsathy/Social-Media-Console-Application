package org.example.service.interfaces;

import org.example.model.Category;

import java.util.List;

public interface CategoryServiceInterface {
    List<Category> getAllCategoryService();
    String getCategoryName(int categoryId);
}
