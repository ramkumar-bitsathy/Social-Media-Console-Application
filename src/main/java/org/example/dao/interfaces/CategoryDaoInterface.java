package org.example.dao.interfaces;

import org.example.model.Category;

import java.util.List;

public interface CategoryDaoInterface {
    String getCategory(int categoryId);

    List<Category> getAllCategory();
}
