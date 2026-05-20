package com.clothingstore.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Order model represents a customer order with status, payment, and total.
 * customerName is populated via JOIN query for admin display purposes.
 */
public class Order {
    private int orderId;
    private int userId;
    private String customerName; // populated via JOIN with users table
    private double totalAmount;
    private String status;
    private String paymentMethod;
    private LocalDate paymentDate;
    private LocalDateTime orderDate;

    public Order() {}

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
}
