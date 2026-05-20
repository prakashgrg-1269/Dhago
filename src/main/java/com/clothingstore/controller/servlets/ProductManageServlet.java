package com.clothingstore.controller.servlets;

import com.clothingstore.dao.ProductDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ProductManageServlet shows admin product list with edit/delete options.
 */
@WebServlet(name = "ProductManageServlet", urlPatterns = {"/admin/productmanage"})
public class ProductManageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("products", new ProductDAO().fetchAllProducts());
        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/productmanage.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Delete product
        int productId = Integer.parseInt(request.getParameter("productId"));
        boolean isDeleted = new ProductDAO().deleteProduct(productId);
        if (!isDeleted) {
            System.out.println("Unable to delete product: " + productId);
        }
        response.sendRedirect(request.getContextPath() + "/admin/productmanage");
    }
}
