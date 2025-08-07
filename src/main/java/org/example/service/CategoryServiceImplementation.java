package org.example.service;

import org.example.dao.CategoryDaoImplementation;
import org.example.dao.interfaces.CategoryDaoInterface;
import org.example.model.Category;
import org.example.service.interfaces.CategoryServiceInterface;

import java.util.List;

public class CategoryServiceImplementation implements CategoryServiceInterface {
    private static final CategoryDaoInterface categoryDAO = new CategoryDaoImplementation();

    public String getCategoryName(int categoryId) {
        return categoryDAO.getCategory(categoryId);
    }

    public List<Category> getAllCategoryService() {
        return categoryDAO.getAllCategory();
    }
}
