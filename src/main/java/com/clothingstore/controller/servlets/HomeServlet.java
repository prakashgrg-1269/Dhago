package com.clothingstore.controller.servlets;

import com.clothingstore.dao.CategoryDAO;
import com.clothingstore.dao.ProductDAO;
import com.clothingstore.model.Category;
import com.clothingstore.model.Product;
import com.clothingstore.model.User;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

/**
 * HomeServlet shows the product list to customers and guests.
 * It supports gender filter, category filter, search, and sorting.
 * Guests (not logged in) can also browse. Only admin is redirected to the dashboard.
 */
@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the user from session (this will be null if nobody is logged in)
        User user = (User) SessionUtil.getAttribute(request, "user");

        // If an admin is logged in, send them to the admin dashboard instead
        if (user != null && "admin".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        // Read the filter values from the URL (these may be null)
        String gender       = request.getParameter("gender");
        String search       = request.getParameter("search");
        String sortBy       = request.getParameter("sort");
        String categoryIdStr = request.getParameter("categoryId");

        ProductDAO pdao = new ProductDAO();
        ArrayList<Product> products;

        if (search != null && !search.isBlank()) {
            // If a gender is also set, search only inside that gender section
            if (gender != null && !gender.isBlank()) {
                products = pdao.searchProductsByGender(search, gender);
                request.setAttribute("selectedGender", gender);
            } else {
                products = pdao.searchProducts(search);
            }
            request.setAttribute("search", search);

        } else if (categoryIdStr != null && !categoryIdStr.isBlank()) {
            // Filter by a specific category inside a gender section
            int categoryId = Integer.parseInt(categoryIdStr);
            products = pdao.fetchProductsByCategoryAndGender(categoryId, gender, sortBy);
            request.setAttribute("selectedGender", gender);
            request.setAttribute("selectedCategoryId", categoryId);

        } else if (gender != null && !gender.isBlank()) {
            // Filter by gender only, with optional sorting
            products = pdao.fetchProductsByGenderSorted(gender, sortBy);
            request.setAttribute("selectedGender", gender);

        } else {
            // No filter - show all products with optional sorting
            products = pdao.fetchAllProductsSorted(sortBy);
        }

        // If a gender is selected, also load its categories for the filter buttons
        if (gender != null && !gender.isBlank()) {
            CategoryDAO cdao = new CategoryDAO();
            ArrayList<Category> genderCategories = cdao.fetchCategoriesByGender(gender);
            request.setAttribute("genderCategories", genderCategories);
        }

        // Send the product list to the JSP page to display
        request.setAttribute("products", products);
        request.setAttribute("sortBy", sortBy);
        RequestDispatcher rd = request.getRequestDispatcher("/pages/productlist.jsp");
        rd.forward(request, response);
    }
}
