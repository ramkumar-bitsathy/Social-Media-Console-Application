package org.example.dao;

import org.example.dao.interfaces.CategoryDaoInterface;
import org.example.model.Category;
import org.example.utils.AppLogger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class CategoryDaoImplementation implements CategoryDaoInterface {
    private final Connection connection = AbstractDao.getConnection();
    Logger logger = AppLogger.getLogger();

    /**
     * gets Category name by given id
     * @param categoryId - given id
     * @return - Category name
     */
    @Override
    public String getCategory(int categoryId) {
        String sql = "Select category from categories where categoryid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                return rs.getString("category");
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return "Undefined";
    }

    /**
     * List of all category
     * @return - list
     */
    @Override
    public List<Category> getAllCategory() {
        String sql = "Select * from categories";
        List<Category> categories = new ArrayList<>();
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Category category = new Category();
                category.setCategoryId(rs.getInt("categoryid"));
                category.setCategory(rs.getString("category"));
                categories.add(category);
            }
        }catch (Exception e){
            logger.severe(e+"");
            System.out.println("Database Exception occurred.");
        }
        return categories;
    }

}
