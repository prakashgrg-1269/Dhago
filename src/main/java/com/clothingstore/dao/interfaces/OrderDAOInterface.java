package com.clothingstore.dao.interfaces;

import com.clothingstore.model.Order;
import com.clothingstore.model.OrderItem;
import java.util.ArrayList;

public interface OrderDAOInterface {
    int insertOrder(Order order);
    boolean insertOrderItem(OrderItem item);
    ArrayList<Order> fetchOrdersByUser(int userId);
    ArrayList<Order> fetchAllOrders();
    ArrayList<OrderItem> fetchOrderItems(int orderId);
    boolean updateOrderStatus(int orderId, String status);
    Order getOrderById(int orderId);
}
