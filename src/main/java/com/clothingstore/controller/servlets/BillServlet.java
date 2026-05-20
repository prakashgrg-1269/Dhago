package com.clothingstore.controller.servlets;

import com.clothingstore.dao.OrderDAO;
import com.clothingstore.dao.ProductDAO;
import com.clothingstore.model.Order;
import com.clothingstore.model.OrderItem;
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
import java.util.HashMap;

/**
 * BillServlet generates an invoice for a specific order.
 * Generated dynamically from existing tables - no separate bill table.
 */
@WebServlet(name = "BillServlet", urlPatterns = {"/bill"})
public class BillServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) SessionUtil.getAttribute(request, "user");
        int orderId = Integer.parseInt(request.getParameter("orderId"));

        OrderDAO odao = new OrderDAO();
        ProductDAO pdao = new ProductDAO();

        // Find the order
        Order order = odao.getOrderById(orderId);
        if (order == null || order.getUserId() != user.getUserId()) {
            response.sendRedirect(request.getContextPath() + "/order");
            return;
        }

        ArrayList<OrderItem> items = odao.fetchOrderItems(orderId);

        // Build product names map with String key for JSTL EL access
        HashMap<String, String> productNames = new HashMap<>();
        for (OrderItem item : items) {
            Product p = pdao.getProductById(item.getProductId());
            if (p != null) productNames.put(String.valueOf(item.getProductId()), p.getName());
        }

        request.setAttribute("order", order);
        request.setAttribute("items", items);
        request.setAttribute("productNames", productNames);
        request.setAttribute("user", user);

        RequestDispatcher rd = request.getRequestDispatcher("/pages/bill.jsp");
        rd.forward(request, response);
    }
}
