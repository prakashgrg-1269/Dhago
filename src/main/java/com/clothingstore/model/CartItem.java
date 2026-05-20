package com.clothingstore.model;

/**
 * CartItem model represents an item in the customer's session cart.
 * This is not persisted in database - lives in session only.
 */
public class CartItem {
    private int productId;
    private String productName;
    private double unitPrice;
    private int quantity;
    private String size;
    private String imageUrl;

    public CartItem() {}

    public CartItem(int productId, String productName, double unitPrice, int quantity, String size, String imageUrl) {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.size = size;
        this.imageUrl = imageUrl;
    }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    // Subtotal for this line
    public double getSubtotal() { return unitPrice * quantity; }
}
