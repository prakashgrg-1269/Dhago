package com.clothingstore.controller.servlets;

import com.clothingstore.dao.CategoryDAO;
import com.clothingstore.dao.ProductDAO;
import com.clothingstore.model.Category;
import com.clothingstore.model.Product;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ProductDetailServlet shows a single product with full details including category.
 */
@WebServlet(name = "ProductDetailServlet", urlPatterns = {"/product"})
public class ProductDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        Product product = new ProductDAO().getProductById(productId);

        if (product == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        // Fetch category for display on product detail page
        Category category = new CategoryDAO().getCategoryById(product.getCategoryId());

        request.setAttribute("product", product);
        request.setAttribute("category", category);
        RequestDispatcher rd = request.getRequestDispatcher("/pages/productdetail.jsp");
        rd.forward(request, response);
    }
}
