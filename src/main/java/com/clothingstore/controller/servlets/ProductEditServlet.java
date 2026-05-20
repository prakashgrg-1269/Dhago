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
 * ProductEditServlet handles admin editing an existing product.
 * doGet shows form pre-filled with product data, doPost saves changes.
 */
@WebServlet(name = "ProductEditServlet", urlPatterns = {"/admin/productedit"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 50
)
public class ProductEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        Product product = new ProductDAO().getProductById(productId);

        if (product == null) {
            response.sendRedirect(request.getContextPath() + "/admin/productmanage");
            return;
        }
        request.setAttribute("product", product);
        request.setAttribute("categories", new CategoryDAO().fetchAllCategories());
        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/productedit.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));
        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        String oldImage = request.getParameter("oldImage");

        // Try to upload new image, otherwise keep old one
        request.getRequestDispatcher("/upload").include(request, response);
        String upload = String.valueOf(request.getAttribute("upload"));
        String imageUrl = upload.equals("success")
                ? String.valueOf(request.getAttribute("file"))
                : oldImage;

        Product product = new Product();
        product.setProductId(productId);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStockQuantity(stock);
        product.setCategoryId(categoryId);
        product.setImageUrl(imageUrl);

        boolean updated = new ProductDAO().updateProduct(product);
        if (updated) {
            response.sendRedirect(request.getContextPath() + "/admin/productmanage");
        } else {
            request.setAttribute("error", "Failed to update product!");
            request.setAttribute("product", product);
            request.setAttribute("categories", new CategoryDAO().fetchAllCategories());
            RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/productedit.jsp");
            rd.forward(request, response);
        }
    }
}
