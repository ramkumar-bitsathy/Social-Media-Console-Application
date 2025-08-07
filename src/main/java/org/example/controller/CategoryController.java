package org.example.controller;

import org.example.model.Category;
import org.example.service.CategoryServiceImplementation;
import org.example.utils.ScannerSingleton;

import java.util.List;
import java.util.Scanner;

public class CategoryController {
    private static Scanner scanner = ScannerSingleton.getInstance();

    static CategoryServiceImplementation categoryServiceImplementation = new CategoryServiceImplementation();


    /**
     * Controls category name for given category id
     * @param categoryId - category Id
     * @return - Category Name
     */
    public static String getCategoryName(int categoryId){
        return categoryServiceImplementation.getCategoryName(categoryId);
    }

    /**
     * List of all available Categories
     * @return - List<Category>
     */
    public static List<Category> getAllCategoryController() {
        return categoryServiceImplementation.getAllCategoryService();
    }


}
