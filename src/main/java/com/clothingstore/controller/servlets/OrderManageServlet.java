package com.clothingstore.controller.servlets;

import com.clothingstore.dao.OrderDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * OrderManageServlet shows admin all orders with status update.
 */
@WebServlet(name = "OrderManageServlet", urlPatterns = {"/admin/ordermanage"})
public class OrderManageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("orders", new OrderDAO().fetchAllOrders());
        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/ordermanage.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String status = request.getParameter("status");
        new OrderDAO().updateOrderStatus(orderId, status);
        response.sendRedirect(request.getContextPath() + "/admin/ordermanage");
    }
}
