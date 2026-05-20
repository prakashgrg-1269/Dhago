package com.clothingstore.dao;

import com.clothingstore.dao.interfaces.CategoryDAOInterface;
import com.clothingstore.model.Category;
import com.clothingstore.utilities.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * DAO class for Category. Handles all database operations for categories table.
 */
public class CategoryDAO implements CategoryDAOInterface {

    private Connection conn;
    private boolean isConnectionError = false;

    public CategoryDAO() {
        try {
            conn = DBConfig.getConnection();
        } catch (SQLException | ClassNotFoundException ex) {
            isConnectionError = true;
            System.out.println("CategoryDAO connection error: " + ex.getLocalizedMessage());
        }
    }

    public boolean isConnectionError() { return isConnectionError; }

    private Category mapCategory(ResultSet rs) throws SQLException {
        Category cat = new Category();
        cat.setCategoryId(rs.getInt("category_id"));
        cat.setName(rs.getString("name"));
        cat.setGender(rs.getString("gender"));
        cat.setDescription(rs.getString("description"));
        return cat;
    }

    @Override
    public ArrayList<Category> fetchAllCategories() {
        ArrayList<Category> categories = new ArrayList<>();
        final String SQL = "SELECT * FROM categories";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) categories.add(mapCategory(rs));
        } catch (SQLException ex) {
            System.out.println("fetchAllCategories error: " + ex.getLocalizedMessage());
        }
        return categories;
    }

    // Fetch categories for a specific gender (for filter buttons)
    public ArrayList<Category> fetchCategoriesByGender(String gender) {
        ArrayList<Category> categories = new ArrayList<>();
        final String SQL = "SELECT * FROM categories WHERE gender=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, gender);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) categories.add(mapCategory(rs));
        } catch (SQLException ex) {
            System.out.println("fetchCategoriesByGender error: " + ex.getLocalizedMessage());
        }
        return categories;
    }

    // Get single category by ID for product detail page
    public Category getCategoryById(int categoryId) {
        final String SQL = "SELECT * FROM categories WHERE category_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapCategory(rs);
        } catch (SQLException ex) {
            System.out.println("getCategoryById error: " + ex.getLocalizedMessage());
        }
        return null;
    }

    @Override
    public boolean insertCategory(String name, String gender, String description) {
        final String SQL = "INSERT INTO categories (name, gender, description) VALUES (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setString(3, description);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("insertCategory error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public boolean deleteCategory(int categoryId) {
        final String SQL = "DELETE FROM categories WHERE category_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, categoryId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("deleteCategory error: " + ex.getLocalizedMessage());
            return false;
        }
    }
}
