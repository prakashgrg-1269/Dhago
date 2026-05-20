package com.clothingstore.dao;

import com.clothingstore.dao.interfaces.OrderDAOInterface;
import com.clothingstore.model.Order;
import com.clothingstore.model.OrderItem;
import com.clothingstore.utilities.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * DAO class for Order and OrderItem.
 * Handles all database operations for orders and order_items tables.
 * Includes aggregate analytics queries for admin dashboard and analytics page.
 */
public class OrderDAO implements OrderDAOInterface {

    private Connection conn;
    private boolean isConnectionError = false;

    public OrderDAO() {
        try {
            conn = DBConfig.getConnection();
        } catch (SQLException | ClassNotFoundException ex) {
            isConnectionError = true;
            System.out.println("OrderDAO connection error: " + ex.getLocalizedMessage());
        }
    }

    public boolean isConnectionError() { return isConnectionError; }

    // Map ResultSet row to Order object
    private Order mapOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setStatus(rs.getString("status"));
        order.setPaymentMethod(rs.getString("payment_method"));
        order.setOrderDate(rs.getObject("order_date", LocalDateTime.class));
        return order;
    }

    @Override
    public int insertOrder(Order order) {
        final String SQL = "INSERT INTO orders (user_id, total_amount, status, payment_method) VALUES (?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserId());
            ps.setDouble(2, order.getTotalAmount());
            ps.setString(3, "pending");
            ps.setString(4, order.getPaymentMethod());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException ex) {
            System.out.println("insertOrder error: " + ex.getLocalizedMessage());
        }
        return -1;
    }

    @Override
    public boolean insertOrderItem(OrderItem item) {
        final String SQL = "INSERT INTO order_items (order_id, product_id, quantity, unit_price, size) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getUnitPrice());
            ps.setString(5, item.getSize());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("insertOrderItem error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public ArrayList<Order> fetchOrdersByUser(int userId) {
        ArrayList<Order> orders = new ArrayList<>();
        final String SQL = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) orders.add(mapOrder(rs));
        } catch (SQLException ex) {
            System.out.println("fetchOrdersByUser error: " + ex.getLocalizedMessage());
        }
        return orders;
    }

    @Override
    public ArrayList<Order> fetchAllOrders() {
        ArrayList<Order> orders = new ArrayList<>();
        // JOIN with users to get customer name for admin order manage page
        final String SQL = "SELECT o.*, u.name as customer_name FROM orders o " +
                           "JOIN users u ON o.user_id = u.user_id ORDER BY o.order_date DESC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order order = mapOrder(rs);
                order.setCustomerName(rs.getString("customer_name"));
                orders.add(order);
            }
        } catch (SQLException ex) {
            System.out.println("fetchAllOrders error: " + ex.getLocalizedMessage());
        }
        return orders;
    }

    // Fetch only the most recent N orders for dashboard
    public ArrayList<Order> fetchRecentOrders(int limit) {
        ArrayList<Order> orders = new ArrayList<>();
        final String SQL = "SELECT * FROM orders ORDER BY order_date DESC LIMIT ?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) orders.add(mapOrder(rs));
        } catch (SQLException ex) {
            System.out.println("fetchRecentOrders error: " + ex.getLocalizedMessage());
        }
        return orders;
    }

    @Override
    public ArrayList<OrderItem> fetchOrderItems(int orderId) {
        ArrayList<OrderItem> items = new ArrayList<>();
        final String SQL = "SELECT * FROM order_items WHERE order_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                OrderItem item = new OrderItem();
                item.setItemId(rs.getInt("item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setProductId(rs.getInt("product_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setUnitPrice(rs.getDouble("unit_price"));
                item.setSize(rs.getString("size"));
                items.add(item);
            }
        } catch (SQLException ex) {
            System.out.println("fetchOrderItems error: " + ex.getLocalizedMessage());
        }
        return items;
    }

    @Override
    public boolean updateOrderStatus(int orderId, String status) {
        final String SQL = "UPDATE orders SET status=? WHERE order_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("updateOrderStatus error: " + ex.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public Order getOrderById(int orderId) {
        final String SQL = "SELECT * FROM orders WHERE order_id=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapOrder(rs);
        } catch (SQLException ex) {
            System.out.println("getOrderById error: " + ex.getLocalizedMessage());
        }
        return null;
    }

    // ============ Dashboard Analytics ============

    // Total number of orders
    public int totalOrders() {
        final String SQL = "SELECT COUNT(*) as count FROM orders";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException ex) {
            System.out.println("totalOrders error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Total revenue from delivered orders only
    public double totalRevenue() {
        final String SQL = "SELECT COALESCE(SUM(total_amount), 0) as revenue FROM orders WHERE status='delivered'";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("revenue");
        } catch (SQLException ex) {
            System.out.println("totalRevenue error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Count of orders placed today
    public int ordersToday() {
        final String SQL = "SELECT COUNT(*) as count FROM orders WHERE DATE(order_date) = CURDATE()";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException ex) {
            System.out.println("ordersToday error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Count of pending orders
    public int pendingOrders() {
        final String SQL = "SELECT COUNT(*) as count FROM orders WHERE status='pending'";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException ex) {
            System.out.println("pendingOrders error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Total customers (users with role customer)
    public int totalCustomers() {
        final String SQL = "SELECT COUNT(*) as count FROM users WHERE role='customer'";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException ex) {
            System.out.println("totalCustomers error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Weekly order dates for bar chart (last 7 days)
    public ArrayList<String> getWeeklyOrderDates() {
        ArrayList<String> dates = new ArrayList<>();
        final String SQL = "SELECT DATE(order_date) AS order_day FROM orders " +
                           "WHERE order_date >= DATE_SUB(CURDATE(), INTERVAL 6 DAY) " +
                           "GROUP BY DATE(order_date) ORDER BY order_day ASC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) dates.add(rs.getString("order_day"));
        } catch (SQLException ex) {
            System.out.println("getWeeklyOrderDates error: " + ex.getLocalizedMessage());
        }
        return dates;
    }

    // Weekly order counts for bar chart (last 7 days)
    public ArrayList<Integer> getWeeklyOrderCounts() {
        ArrayList<Integer> counts = new ArrayList<>();
        final String SQL = "SELECT COUNT(*) AS count FROM orders " +
                           "WHERE order_date >= DATE_SUB(CURDATE(), INTERVAL 6 DAY) " +
                           "GROUP BY DATE(order_date) ORDER BY DATE(order_date) ASC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) counts.add(rs.getInt("count"));
        } catch (SQLException ex) {
            System.out.println("getWeeklyOrderCounts error: " + ex.getLocalizedMessage());
        }
        return counts;
    }

    // ============ Analytics Page Queries ============

    // Orders grouped by status for doughnut chart
    public ArrayList<String> getOrderStatusLabels() {
        ArrayList<String> labels = new ArrayList<>();
        final String SQL = "SELECT status, COUNT(*) as count FROM orders GROUP BY status";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) labels.add(rs.getString("status"));
        } catch (SQLException ex) {
            System.out.println("getOrderStatusLabels error: " + ex.getLocalizedMessage());
        }
        return labels;
    }

    public ArrayList<Integer> getOrderStatusCounts() {
        ArrayList<Integer> counts = new ArrayList<>();
        final String SQL = "SELECT status, COUNT(*) as count FROM orders GROUP BY status";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) counts.add(rs.getInt("count"));
        } catch (SQLException ex) {
            System.out.println("getOrderStatusCounts error: " + ex.getLocalizedMessage());
        }
        return counts;
    }

    // Revenue per day for last 30 days (line chart)
    public ArrayList<String> getMonthlyRevenueDates() {
        ArrayList<String> dates = new ArrayList<>();
        final String SQL = "SELECT DATE(order_date) AS day FROM orders " +
                           "WHERE order_date >= DATE_SUB(CURDATE(), INTERVAL 29 DAY) " +
                           "AND status='delivered' GROUP BY DATE(order_date) ORDER BY day ASC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) dates.add(rs.getString("day"));
        } catch (SQLException ex) {
            System.out.println("getMonthlyRevenueDates error: " + ex.getLocalizedMessage());
        }
        return dates;
    }

    public ArrayList<Double> getMonthlyRevenueAmounts() {
        ArrayList<Double> amounts = new ArrayList<>();
        final String SQL = "SELECT COALESCE(SUM(total_amount),0) AS revenue FROM orders " +
                           "WHERE order_date >= DATE_SUB(CURDATE(), INTERVAL 29 DAY) " +
                           "AND status='delivered' GROUP BY DATE(order_date) ORDER BY DATE(order_date) ASC";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) amounts.add(rs.getDouble("revenue"));
        } catch (SQLException ex) {
            System.out.println("getMonthlyRevenueAmounts error: " + ex.getLocalizedMessage());
        }
        return amounts;
    }

    // Orders by payment method breakdown
    public int countByPaymentMethod(String method) {
        final String SQL = "SELECT COUNT(*) as count FROM orders WHERE payment_method=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, method);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException ex) {
            System.out.println("countByPaymentMethod error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Average order value using AVG aggregate function
    public double avgOrderValue() {
        final String SQL = "SELECT AVG(total_amount) as avg_val FROM orders WHERE status != 'cancelled'";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("avg_val");
        } catch (SQLException ex) {
            System.out.println("avgOrderValue error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Count orders by a specific status
    public int countByStatus(String status) {
        final String SQL = "SELECT COUNT(*) as count FROM orders WHERE status=?";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException ex) {
            System.out.println("countByStatus error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Top 5 spending customers using JOIN and GROUP BY (Week 10 lecture pattern)
    public ArrayList<String> getTopCustomerNames() {
        ArrayList<String> names = new ArrayList<>();
        final String SQL = "SELECT u.name, SUM(o.total_amount) AS total_spend " +
                           "FROM orders o JOIN users u ON o.user_id = u.user_id " +
                           "WHERE o.status != 'cancelled' " +
                           "GROUP BY u.user_id, u.name ORDER BY total_spend DESC LIMIT 5";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) names.add(rs.getString("name"));
        } catch (SQLException ex) {
            System.out.println("getTopCustomerNames error: " + ex.getLocalizedMessage());
        }
        return names;
    }

    public ArrayList<Double> getTopCustomerSpend() {
        ArrayList<Double> spend = new ArrayList<>();
        final String SQL = "SELECT u.name, SUM(o.total_amount) AS total_spend " +
                           "FROM orders o JOIN users u ON o.user_id = u.user_id " +
                           "WHERE o.status != 'cancelled' " +
                           "GROUP BY u.user_id, u.name ORDER BY total_spend DESC LIMIT 5";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) spend.add(rs.getDouble("total_spend"));
        } catch (SQLException ex) {
            System.out.println("getTopCustomerSpend error: " + ex.getLocalizedMessage());
        }
        return spend;
    }


    // ===== Daily, Monthly, Yearly sales (for dashboard cards) =====

    // Number of orders placed today
    public int ordersTodayCount() {
        return ordersToday();
    }

    // Total revenue from orders placed today (delivered only)
    public double revenueToday() {
        final String SQL = "SELECT COALESCE(SUM(total_amount),0) AS rev FROM orders " +
                           "WHERE DATE(order_date) = CURDATE() AND status='delivered'";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("rev");
        } catch (SQLException ex) {
            System.out.println("revenueToday error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Number of orders placed this month
    public int ordersThisMonth() {
        final String SQL = "SELECT COUNT(*) AS c FROM orders " +
                           "WHERE MONTH(order_date) = MONTH(CURDATE()) " +
                           "AND YEAR(order_date) = YEAR(CURDATE())";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("c");
        } catch (SQLException ex) {
            System.out.println("ordersThisMonth error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Total revenue this month (delivered only)
    public double revenueThisMonth() {
        final String SQL = "SELECT COALESCE(SUM(total_amount),0) AS rev FROM orders " +
                           "WHERE MONTH(order_date) = MONTH(CURDATE()) " +
                           "AND YEAR(order_date) = YEAR(CURDATE()) AND status='delivered'";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("rev");
        } catch (SQLException ex) {
            System.out.println("revenueThisMonth error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Number of orders placed this year
    public int ordersThisYear() {
        final String SQL = "SELECT COUNT(*) AS c FROM orders WHERE YEAR(order_date) = YEAR(CURDATE())";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("c");
        } catch (SQLException ex) {
            System.out.println("ordersThisYear error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

    // Total revenue this year (delivered only)
    public double revenueThisYear() {
        final String SQL = "SELECT COALESCE(SUM(total_amount),0) AS rev FROM orders " +
                           "WHERE YEAR(order_date) = YEAR(CURDATE()) AND status='delivered'";
        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("rev");
        } catch (SQLException ex) {
            System.out.println("revenueThisYear error: " + ex.getLocalizedMessage());
        }
        return 0;
    }

}