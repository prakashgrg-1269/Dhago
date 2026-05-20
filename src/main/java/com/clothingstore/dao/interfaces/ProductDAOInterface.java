package com.clothingstore.dao.interfaces;

import com.clothingstore.model.Product;
import java.util.ArrayList;

public interface ProductDAOInterface {
    ArrayList<Product> fetchAllProducts();
    ArrayList<Product> fetchAllProductsSorted(String sortBy);
    ArrayList<Product> fetchProductsByCategory(int categoryId);
    ArrayList<Product> fetchProductsByGender(String gender);
    ArrayList<Product> fetchProductsByGenderSorted(String gender, String sortBy);
    ArrayList<Product> searchProducts(String keyword);
    Product getProductById(int productId);
    boolean insertProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(int productId);
    boolean updateStock(int productId, int quantity);
    int countAllProducts();
}
