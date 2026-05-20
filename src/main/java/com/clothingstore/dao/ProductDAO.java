package com.clothingstore.dao;

import com.clothingstore.dao.interfaces.ProductDAOInterface;
import com.clothingstore.model.Product;
import com.clothingstore.utilities.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * DAO class for Product. Handles all database operations for products table.
 * Includes sorting, searching, gender filtering, low stock, and top selling queries.
 */
public class ProductDAO implements ProductDAOInterface {

    private Connection conn;
    private boolean isConnectionError = false;

    public ProductDAO() {
        try {
            conn = DBConfig.getConnection();
        } catch (SQLException | ClassNotFoundException ex) {
            isConnectionError = true;
            System.out.println("ProductDAO connection error: " + ex.getLocalizedMessage());
        }
    }

    public boolean isConnectionError() { return isConnectionError; }

    // Map ResultSet row to Product object
    private Product mapProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setProductId(rs.getInt("product_id"));
        p.setCategoryId(rs.getInt("category_id"));
        p.setName(rs.getString("name"));
        p.setDescription(rs.getString("description"));
        p.setPrice(rs.getDouble("price"));
        p.setStockQuantity(rs.getInt("stock_quantity"));
        p.setImageUrl(rs.getString("image_url"));
        return p;
    }

    // Convert sortBy param to safe SQL ORDER BY clause
    private String getOrderByClause(String sortBy) {
        if ("price_asc".equals(sortBy))  return " ORDER BY price ASC";
        if ("price_desc".equals(sortBy)) return " ORDER BY price DESC";
        if ("name_asc".equals(sortBy))   return " ORDER BY name ASC";
        return "";
    }

    @Override
    public ArrayList<Product> fetchAllProducts() {
        return fetchAllProductsSorted(null);
    }

    @Override
    public ArrayList<Product> fetchAllProductsSorted(String sortBy) {
        ArrayList<Product> products = new ArrayList<>();
        final String SQL = "SELECT * FROM products" + getOrderByClause(sortBy);
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) products.add(mapProduct(rs));
        } catch (SQLException ex) {
            System.out.println("fetchAllProductsSorted error: " + ex.getLocalizedMessage());
        }
        return products;
    }

    @Override
    public ArrayList<Product> fetchProductsByCategory(int categoryId) {
        ArrayList<Product> products = new ArrayList<>();
        final String SQL = "SELECT * FROM products WHERE category_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) products.add(mapProduct(rs));
        } catch (SQLException ex) {
            System.out.println("fetchProductsByCategory error: " + ex.getLocalizedMessage());
        }
        return products;
    }

    @Override
    public ArrayList<Product> fetchProductsByGender(String gender) {
        return fetchProductsByGenderSorted(gender, null);
    }

    @Override
    public ArrayList<Product> fetchProductsByGenderSorted(String gender, String sortBy) {
        ArrayList<Product> products = new ArrayList<>();
        String orderBy = getOrderByClause(sortBy)
                .replace("price", "p.price")
                .replace("name", "p.name");
        final String SQL = "SELECT p.* FROM products p JOIN categories c ON p.category_id=c.category_id WHERE c.gender=?" + orderBy;
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, gender);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) products.add(mapProduct(rs));
        } catch (SQLException ex) {
            System.out.println("fetchProductsByGenderSorted error: " + ex.getLocalizedMessage());
        }
        return products;
    }

    // Fetch products by category and gender with optional sort
    public ArrayList<Product> fetchProductsByCategoryAndGender(int categoryId, String gender, String sortBy) {
        ArrayList<Product> products = new ArrayList<>();
        String orderBy = getOrderByClause(sortBy)
                .replace("price", "p.price")
                .replace("name", "p.name");
        final String SQL = "SELECT p.* FROM products p JOIN categories c ON p.category_id=c.category_id " +
                           "WHERE p.category_id=? AND c.gender=?" + orderBy;
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, categoryId);
            ps.setString(2, gender);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) products.add(mapProduct(rs));
        } catch (SQLException ex) {
            System.out.println("fetchProductsByCategoryAndGender error: " + ex.getLocalizedMessage());
        }
        return products;
    }

    // Search all products by keyword
    @Override
    public ArrayList<Product> searchProducts(String keyword) {
        ArrayList<Product> products = new ArrayList<>();
        final String SQL = "SELECT * FROM products WHERE name LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) products.add(mapProduct(rs));
        } catch (SQLException ex) {
            System.out.println("searchProducts error: " + ex.getLocalizedMessage());
        }
        return products;
    }

    // Search within a specific gender section
    public ArrayList<Product> searchProductsByGender(String keyword, String gender) {
        ArrayList<Product> products = new ArrayList<>();
        final String SQL = "SELECT p.* FROM products p JOIN categories c ON p.category_id=c.category_id " +
                           "WHERE p.name LIKE ? AND c.gender=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, gender);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) products.add(mapProduct(rs));
        } catch (SQLException ex) {
            System.out.println("searchProductsByGender error: " + ex.getLocalizedMessage());
        }
        return products;
    }

    @Override
    public Product getProductById(int productId) {
        final String SQL = "SELECT * FROM products WHERE product_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapProduct(rs);
        } catch (SQLException ex) {
            System.out.println("getProductById error: " + ex.getLocalizedMessage());
        }
        return null;
    }

    @Override
    public boolean insertProduct(Product product) {
        final String SQL = "INSERT INTO products (category_id, name, description, price, stock_quantity, image_url) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getName());
            ps.setString(3, product.getDescription());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getStockQuantity());
            ps.setString(6, product.getImageUrl());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("insertProduct error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public boolean updateProduct(Product product) {
        final String SQL = "UPDATE products SET category_id=?, name=?, description=?, price=?, stock_quantity=?, image_url=? WHERE product_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getName());
            ps.setString(3, product.getDescription());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getStockQuantity());
            ps.setString(6, product.getImageUrl());
            ps.setInt(7, product.getProductId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("updateProduct error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public boolean deleteProduct(int productId) {
        final String SQL = "DELETE FROM products WHERE product_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, productId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("deleteProduct error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public boolean updateStock(int productId, int quantity) {
        // Decrease stock only if sufficient quantity available
        final String SQL = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id=? AND stock_quantity >= ?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, quantity);
            ps.setInt(2, productId);
            ps.setInt(3, quantity);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("updateStock error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public int countAllProducts() {
        final String SQL = "SELECT COUNT(*) AS total FROM products";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException ex) {
            System.out.println("countAllProducts error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Count products with low stock (less than 10)
    public int countLowStockProducts() {
        final String SQL = "SELECT COUNT(*) AS total FROM products WHERE stock_quantity > 0 AND stock_quantity < 10";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException ex) {
            System.out.println("countLowStockProducts error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Fetch products with low stock for dashboard alert table
    public ArrayList<Product> fetchLowStockProducts() {
        ArrayList<Product> products = new ArrayList<>();
        final String SQL = "SELECT * FROM products WHERE stock_quantity > 0 AND stock_quantity < 10 ORDER BY stock_quantity ASC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) products.add(mapProduct(rs));
        } catch (SQLException ex) {
            System.out.println("fetchLowStockProducts error: " + ex.getLocalizedMessage());
        }
        return products;
    }

    // Top 5 selling products by quantity ordered
    public ArrayList<String> getTopSellingProductNames() {
        ArrayList<String> names = new ArrayList<>();
        final String SQL = "SELECT p.name, SUM(oi.quantity) AS total_sold " +
                           "FROM order_items oi JOIN products p ON oi.product_id=p.product_id " +
                           "GROUP BY p.product_id, p.name ORDER BY total_sold DESC LIMIT 5";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) names.add(rs.getString("name"));
        } catch (SQLException ex) {
            System.out.println("getTopSellingProductNames error: " + ex.getLocalizedMessage());
        }
        return names;
    }

    public ArrayList<Integer> getTopSellingProductCounts() {
        ArrayList<Integer> counts = new ArrayList<>();
        final String SQL = "SELECT p.name, SUM(oi.quantity) AS total_sold " +
                           "FROM order_items oi JOIN products p ON oi.product_id=p.product_id " +
                           "GROUP BY p.product_id, p.name ORDER BY total_sold DESC LIMIT 5";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) counts.add(rs.getInt("total_sold"));
        } catch (SQLException ex) {
            System.out.println("getTopSellingProductCounts error: " + ex.getLocalizedMessage());
        }
        return counts;
    }

    // Total sales amount per category using JOIN (Week 10 lecture pattern)
    public ArrayList<String> getSalesByCategoryNames() {
        ArrayList<String> names = new ArrayList<>();
        final String SQL = "SELECT c.name, c.gender, SUM(oi.quantity * oi.unit_price) AS total_sales " +
                           "FROM order_items oi " +
                           "JOIN products p ON oi.product_id = p.product_id " +
                           "JOIN categories c ON p.category_id = c.category_id " +
                           "GROUP BY c.category_id, c.name, c.gender ORDER BY total_sales DESC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) names.add(rs.getString("name") + " (" + rs.getString("gender") + ")");
        } catch (SQLException ex) {
            System.out.println("getSalesByCategoryNames error: " + ex.getLocalizedMessage());
        }
        return names;
    }

    public ArrayList<Double> getSalesByCategory() {
        ArrayList<Double> sales = new ArrayList<>();
        final String SQL = "SELECT c.name, SUM(oi.quantity * oi.unit_price) AS total_sales " +
                           "FROM order_items oi " +
                           "JOIN products p ON oi.product_id = p.product_id " +
                           "JOIN categories c ON p.category_id = c.category_id " +
                           "GROUP BY c.category_id, c.name ORDER BY total_sales DESC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) sales.add(rs.getDouble("total_sales"));
        } catch (SQLException ex) {
            System.out.println("getSalesByCategory error: " + ex.getLocalizedMessage());
        }
        return sales;
    }

}