package com.clothingstore.controller.servlets;

import com.clothingstore.dao.CategoryDAO;
import com.clothingstore.dao.ProductDAO;
import com.clothingstore.model.Product;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ProductAddServlet handles admin adding a new product with image upload.
 */
@WebServlet(name = "ProductAddServlet", urlPatterns = {"/admin/productadd"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 50
)
public class ProductAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("categories", new CategoryDAO().fetchAllCategories());
        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/productadd.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String priceStr = request.getParameter("price");
        String stockStr = request.getParameter("stock");
        String categoryIdStr = request.getParameter("categoryId");

        if (name == null || name.isBlank() || priceStr == null || priceStr.isBlank()) {
            request.setAttribute("error", "Name and price are required!");
            request.setAttribute("categories", new CategoryDAO().fetchAllCategories());
            RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/productadd.jsp");
            rd.forward(request, response);
            return;
        }

        // Delegate to UploadServlet for image upload
        request.getRequestDispatcher("/upload").include(request, response);
        String upload = String.valueOf(request.getAttribute("upload"));
        String imageUrl = upload.equals("success")
                ? String.valueOf(request.getAttribute("file"))
                : "resources/images/image1.png";

        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(Double.parseDouble(priceStr));
        product.setStockQuantity(Integer.parseInt(stockStr));
        product.setCategoryId(Integer.parseInt(categoryIdStr));
        product.setImageUrl(imageUrl);

        boolean isAdded = new ProductDAO().insertProduct(product);
        if (isAdded) {
            response.sendRedirect(request.getContextPath() + "/admin/productmanage");
        } else {
            request.setAttribute("error", "Failed to add product!");
            request.setAttribute("categories", new CategoryDAO().fetchAllCategories());
            RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/productadd.jsp");
            rd.forward(request, response);
        }
    }
}
