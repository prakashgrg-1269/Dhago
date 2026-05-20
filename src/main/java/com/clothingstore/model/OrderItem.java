package com.clothingstore.model;

/**
 * OrderItem model represents a single product line within an order.
 */
public class OrderItem {
    private int itemId;
    private int orderId;
    private int productId;
    private int quantity;
    private double unitPrice;
    private String size; // ENUM: XS, S, M, L, XL, XXL

    public OrderItem() {}

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
}
