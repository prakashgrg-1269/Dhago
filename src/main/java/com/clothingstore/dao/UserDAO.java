package com.clothingstore.dao;

import com.clothingstore.dao.interfaces.UserDAOInterface;
import com.clothingstore.model.User;
import com.clothingstore.utilities.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * DAO class for User. Handles all database operations for users table.
 */
public class UserDAO implements UserDAOInterface {

    private Connection conn;
    private boolean isConnectionError = false;

    public UserDAO() {
        try {
            conn = DBConfig.getConnection();
        } catch (SQLException | ClassNotFoundException ex) {
            isConnectionError = true;
            System.out.println("UserDAO connection error: " + ex.getLocalizedMessage());
        }
    }

    public boolean isConnectionError() { return isConnectionError; }

    private User mapUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setName(rs.getString("name"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getString("role"));
        user.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return user;
    }

    @Override
    public int insertUser(String name, String password, String email) {
        try {
            final String CHECK = "SELECT name FROM users WHERE LOWER(name)=LOWER(?) OR LOWER(email)=LOWER(?)";
            PreparedStatement check = conn.prepareStatement(CHECK);
            check.setString(1, name);
            check.setString(2, email);
            ResultSet rs = check.executeQuery();
            if (rs.next()) return 2;
            final String INSERT = "INSERT INTO users (name, password, email) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(INSERT);
            ps.setString(1, name);
            ps.setString(2, password);
            ps.setString(3, email);
            return ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("insertUser error: " + ex.getLocalizedMessage());
            return 3;
        }
    }

    @Override
    public User getUser(String name) {
        final String SQL = "SELECT * FROM users WHERE name=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapUser(rs);
        } catch (SQLException ex) {
            System.out.println("getUser error: " + ex.getLocalizedMessage());
        }
        return null;
    }

    @Override
    public User getUserById(int userId) {
        final String SQL = "SELECT * FROM users WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapUser(rs);
        } catch (SQLException ex) {
            System.out.println("getUserById error: " + ex.getLocalizedMessage());
        }
        return null;
    }

    @Override
    public boolean updatePassword(int userId, String hashedPassword) {
        final String SQL = "UPDATE users SET password=? WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, hashedPassword);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("updatePassword error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    // Get all customers for admin customers page
    public ArrayList<User> getAllCustomers() {
        ArrayList<User> customers = new ArrayList<>();
        final String SQL = "SELECT * FROM users WHERE role='customer' ORDER BY created_at DESC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) customers.add(mapUser(rs));
        } catch (SQLException ex) {
            System.out.println("getAllCustomers error: " + ex.getLocalizedMessage());
        }
        return customers;
    }
}
