package com.clothingstore.controller.servlets;

import com.clothingstore.dao.OrderDAO;
import com.clothingstore.model.Order;
import com.clothingstore.model.User;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * OrderCancelServlet allows customer to cancel their own order if it is still pending.
 */
@WebServlet(name = "OrderCancelServlet", urlPatterns = {"/ordercancel"})
public class OrderCancelServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) SessionUtil.getAttribute(request, "user");
        int orderId = Integer.parseInt(request.getParameter("orderId"));

        OrderDAO odao = new OrderDAO();
        Order order = odao.getOrderById(orderId);

        // Only allow cancel if order belongs to this user and status is pending
        if (order != null && order.getUserId() == user.getUserId() && "pending".equals(order.getStatus())) {
            odao.updateOrderStatus(orderId, "cancelled");
        }

        response.sendRedirect(request.getContextPath() + "/order");
    }
}
